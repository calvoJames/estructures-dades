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
		expertToTopics.putIfAbsent(expert, new HashSet<>(topics));

		for (String topic : topics) {
			topicToExperts.putIfAbsent(topic, new HashSet<>());
			topicToExperts.get(topic).add(expert);
		}
	}

	public void addTopic(String topic, Collection<String> experts) {
		// Ejercicio 6
	}

	public Collection<String> removeExpert(String name) {
		// Ejercicio 7
		return null;
	}

	public Collection<String> removeTopic(String topic) {
		// Ejercicio 8
		return null;
	}

	public Collection<String> getExperts(Collection<String> topics) {
		// Ejercicio 9
		return null;
	}

}