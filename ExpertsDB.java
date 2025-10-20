
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class ExpertsDB {

    private Map<String, Set<String>> expertToTopics;
    private Map<String, Set<String>> topicToExperts;

    public ExpertsDB() {
        this.expertToTopics = new HashMap<>();
        this.topicToExperts = new HashMap<>();
    }

    public int expertsSize() {
        return expertToTopics.size();
    }

    public int topicsSize() {
        return topicToExperts.size();
    }

    public Set<String> getExperts() {
        return new HashSet<>(expertToTopics.keySet());
    }

    public Set<String> getTopics() {
        return new HashSet<>(topicToExperts.keySet());
    }

    public Set<String> getExperts(String topic) {
        Set<String> experts = topicToExperts.get(topic);
        return new HashSet<>(experts);
    }

    public Set<String> getTopics(String expert) {
        Set<String> topics = expertToTopics.get(expert);
        return new HashSet<>(topics);
    }

    public void addExpert(String expert, Collection<String> topics) {
        expertToTopics.putIfAbsent(expert, new HashSet<>());
        expertToTopics.get(expert).addAll(topics);

        for (String topic : topics) {
            topicToExperts.putIfAbsent(topic, new HashSet<>());
            topicToExperts.get(topic).add(expert);
        }
    }

    public void addTopic(String topic, Collection<String> experts) {
        topicToExperts.putIfAbsent(topic, new HashSet<>());
        topicToExperts.get(topic).addAll(experts);

        for (String expert : experts) {
            expertToTopics.putIfAbsent(expert, new HashSet<>());
            expertToTopics.get(expert).add(topic);
        }
    }

    public Collection<String> removeExpert(String expert) {
        Set<String> topics = expertToTopics.remove(expert);

        if (topics == null) {
            return null;
        }

        for (String topic : topics) {
            Set<String> experts = topicToExperts.get(topic);

            experts.remove(expert);

            if (experts.isEmpty()) {
                topicToExperts.remove(topic);
            }
        }

        return topics;
    }

    public Collection<String> removeTopic(String topic) {
        Set<String> experts = topicToExperts.remove(topic);

        if (experts == null) {
            return null;
        }

        for (String expert : experts) {
            Set<String> topics = expertToTopics.get(expert);

            topics.remove(topic);

            if (topics.isEmpty()) {
                expertToTopics.remove(expert);
            }
        }

        return experts;
    }

    public Collection<String> getExperts(Collection<String> topics) {
        Set<String> commonExperts = null;

        for (String topic : topics) {
            Set<String> experts = topicToExperts.get(topic);

            if (commonExperts == null) {
                commonExperts = new HashSet<>(experts);
            } else {
                commonExperts.retainAll(experts);
                if (commonExperts.isEmpty()) {
                    return null;
                }
            }
        }
        return commonExperts;
    }
}
