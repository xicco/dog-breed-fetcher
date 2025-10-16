package dogapi;

import java.util.List;

public interface BreedFetcher {

    /**
     * Returns a list of sub-breeds for the given breed.
     *
     * @param breed the name of the breed
     * @return a list of sub-breed names (empty if none exist)
     * @throws BreedNotFoundException if the breed is not found or cannot be fetched
     */
    List<String> getSubBreeds(String breed) throws BreedNotFoundException;

    /**
     * Exception class for when a breed cannot be found.
     * This is a checked exception.
     */
    class BreedNotFoundException extends Exception {
        public BreedNotFoundException(String breed) {
            super("Breed not found: " + breed);
        }

        public BreedNotFoundException(String message, Throwable cause) {
            super(message, cause);
        }
    }
}
