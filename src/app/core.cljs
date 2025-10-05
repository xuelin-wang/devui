(ns app.core
  (:require [uix.core :as uix :refer [defui $]]
            [uix.dom]))

(def items ["Inbox" "Archive" "Drafts" "Trash"])

(defui app []
  (let [[selected set-selected] (uix/use-state (first items))
        base-style {:background "#1a1a1a"
                    :border "1px solid #333"
                    :border-radius "6px"
                    :color "inherit"
                    :cursor "pointer"
                    :padding "12px 16px"
                    :text-align "left"
                    :width "100%"}
        selected-style {:background "#2a2a2a"
                        :border-color "#666"}]
    ($ :div {:style {:background "#0e0e0e"
                     :color "#f5f5f5"
                     :display "flex"
                     :font-family "Inter, system-ui, sans-serif"
                     :min-height "100vh"}}
       ($ :div {:style {:border-right "1px solid #1f1f1f"
                        :display "flex"
                        :flex-direction "column"
                        :gap "8px"
                        :padding "24px"
                        :width "240px"}}
          ($ :h2 {:style {:font-size "14px"
                          :font-weight 600
                          :letter-spacing "0.08em"
                          :margin "0 0 12px"
                          :text-transform "uppercase"
                          :color "#9e9e9e"}}
             "Items")
          (for [item items]
            ($ :button {:key item
                        :style (merge base-style (when (= item selected) selected-style))
                        :on-click (fn [_] (set-selected item))}
               item)))
       ($ :div {:style {:flex 1
                        :padding "40px"
                        :display "flex"
                        :align-items "center"
                        :justify-content "center"
                        :background "#141414"}}
          ($ :div {:style {:max-width "480px"
                           :font-size "18px"
                           :line-height 1.6
                           :color "#e0e0e0"}}
             (str selected " clicked"))))))

(defonce root
  (uix.dom/create-root (js/document.getElementById "root")))

(defn render []
  (uix.dom/render-root
   ($ uix/strict-mode
      ($ app))
   root))

(defn ^:export init []
  (render))
