 (def min-bound (atom nil))
 (def max-bound (atom nil))
 (def current-guess (atom nil))
 
 (defn midpoint [a b]
   (int (/ (+ a b) 2)))
 
 (defn start [n m]
   (reset! min-bound n)
   (reset! max-bound m)
   (reset! current-guess (midpoint n m))
   "Я готов...")
 
 (defn guess-my-number []
   @current-guess)
 
 (defn smaller []
   (reset! max-bound (dec @current-guess))
   (reset! current-guess (midpoint @min-bound @max-bound))
   @current-guess)
 
 (defn bigger []
   (reset! min-bound (inc @current-guess))
   (reset! current-guess (midpoint @min-bound @max-bound))
   @current-guess)
