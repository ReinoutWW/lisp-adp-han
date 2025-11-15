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
    (println "4 is odd")))