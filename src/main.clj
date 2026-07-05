(ns main)

;; (let [server-socket (new ServerSocket 8080)]
;;   (while true
;;     (let [socket (.accept server-socket)
;;           in (.getInputStream socket)
;;           out (.getOutputStream socket)])))
;; 

(defn -main []
  (let [hoge 1]
    (println (+ hoge 2))))