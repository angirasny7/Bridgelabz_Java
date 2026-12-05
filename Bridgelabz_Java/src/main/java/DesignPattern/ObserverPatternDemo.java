
package DesignPattern;

import java.util.ArrayList;
import java.util.List;

/*
 * Pattern 19: Observer Pattern
 * Notify registered observers whenever news is updated.
 */

public class ObserverPatternDemo {

    // Observer interface
    interface Observer {
        void update(String news);
    }

    // Subject interface
    interface Subject {
        void registerObserver(Observer observer);
        void removeObserver(Observer observer);
        void notifyObservers();
    }

    // Concrete Subject
    static class NewsAgency implements Subject {

        private List<Observer> observers = new ArrayList<>();
        private String news;

        // Register a new observer
        @Override
        public void registerObserver(Observer observer) {
            observers.add(observer);
        }

        // Remove an observer
        @Override
        public void removeObserver(Observer observer) {
            observers.remove(observer);
        }

        // Update news and notify observers
        public void setNews(String news) {
            this.news = news;
            notifyObservers();
        }

        // Notify all registered observers
        @Override
        public void notifyObservers() {
            for (Observer observer : observers) {
                observer.update(news);
            }
        }
    }

    // Concrete Observer
    static class NewsChannel implements Observer {

        private String channelName;

        public NewsChannel(String channelName) {
            this.channelName = channelName;
        }

        @Override
        public void update(String news) {
            System.out.println(
                    channelName + " received news: " + news
            );
        }
    }

    // Main method
    public static void main(String[] args) {

        // Create news agency
        NewsAgency agency = new NewsAgency();

        // Create observers
        Observer channel1 = new NewsChannel("Channel A");
        Observer channel2 = new NewsChannel("Channel B");
        Observer channel3 = new NewsChannel("Channel C");

        // Register observers
        agency.registerObserver(channel1);
        agency.registerObserver(channel2);
        agency.registerObserver(channel3);

        // Publish news
        System.out.println("First News Update:");
        agency.setNews("India wins the cricket match!");

        System.out.println();

        // Remove one observer
        agency.removeObserver(channel3);

        // Publish another update
        System.out.println("Second News Update:");
        agency.setNews("New technology launched in India!");
    }
}
