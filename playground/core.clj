(ns playground.core)

(def nums [1 2 3 4 5])

(map inc nums)         ; [2 3 4 5 6]
(filter even? nums)    ; (2 4)
(reduce + nums)        ; 15

(def person {:name "Reinout"
             :role :engineer})

(:name person)         ; "Reinout"
(assoc person :role :lisp-nerd)

(defmacro unless [condition & body]
  `(if (not ~condition)
     (do ~@body)))




(defn -main
  []
  (unless (even? 4)
    (println "4 is even"))
  (unless (odd? 4)
    (doseq [x (range 10)]
      (if (> x 1)
        (println "larger than one: " x)
        (println "not larger :(" x)))))

;; Call -main when the namespace loads (for REPL/testing)
(-main)

;; ============================================
;; Breadth-First Search (BFS) Example
;; ============================================

;; Represent a graph as a map: node -> [neighbors]
(def example-graph
  {:A [:B :C]
   :B [:A :D :E]
   :C [:A :F]
   :D [:B]
   :E [:B :F]
   :F [:C :E]})

;; BFS: Find shortest path from start to target
(defn bfs-shortest-path
  "Find shortest path from start to target using BFS.
   Returns the path as a vector, or nil if not found."
  [graph start target]
  (loop [queue [[start]]           ; Queue of paths to explore
         visited #{start}]         ; Set of visited nodes
    (when (seq queue)
      (let [current-path (first queue)
            current-node (peek current-path)
            remaining-queue (rest queue)]
        (if (= current-node target)
          ;; Found target! Return reversed path (we built it backwards)
          (vec (reverse current-path))
          ;; Explore neighbors
          (let [neighbors (get graph current-node [])
                unvisited-neighbors (filter #(not (visited %)) neighbors)
                new-paths (for [neighbor unvisited-neighbors]
                            (conj current-path neighbor))
                new-visited (into visited unvisited-neighbors)]
            (recur (into remaining-queue new-paths)
                   new-visited)))))))

;; BFS: Traverse all nodes reachable from start
(defn bfs-traverse
  "Traverse all nodes reachable from start using BFS.
   Returns a vector of nodes in BFS order."
  [graph start]
  (loop [queue [start]              ; Queue of nodes to visit
         visited #{}                ; Set of visited nodes
         result []]                 ; Result vector
    (if (empty? queue)
      result
      (let [current-node (first queue)
            remaining-queue (rest queue)]
        (if (visited current-node)
          ;; Already visited, skip
          (recur remaining-queue visited result)
          ;; Visit this node and add neighbors to queue
          (let [neighbors (get graph current-node [])
                new-visited (conj visited current-node)
                new-result (conj result current-node)
                new-queue (into remaining-queue neighbors)]
            (recur new-queue new-visited new-result)))))))

;; Example usage:
(println "\n=== BFS Examples ===")
(println "Shortest path from A to F:" (bfs-shortest-path example-graph :A :F))
(println "Shortest path from B to C:" (bfs-shortest-path example-graph :B :C))
(println "BFS traversal from A:" (bfs-traverse example-graph :A))
(println "BFS traversal from D:" (bfs-traverse example-graph :D))