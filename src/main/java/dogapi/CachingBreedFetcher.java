package dogapi;

import java.util.*;

public class CachingBreedFetcher implements BreedFetcher {
    private final BreedFetcher fetcher;
    private final Map<String, List<String>> cache = new HashMap<>();
    private int callsMade = 0;

    public CachingBreedFetcher(BreedFetcher fetcher) {
        this.fetcher = fetcher;
    }

    @Override
    public List<String> getSubBreeds(String breed) throws BreedNotFoundException {
        // return cached if available
        if (cache.containsKey(breed.toLowerCase())) {
            return cache.get(breed.toLowerCase());
        }

        callsMade++; // increment every time we call underlying fetcher

        try {
            List<String> result = fetcher.getSubBreeds(breed);
            cache.put(breed.toLowerCase(), result); // cache only successful results
            return result;
        } catch (BreedNotFoundException e) {
            throw e; // propagate exception, do NOT cache
        }
    }

    public int getCallsMade() {
        return callsMade;
    }
}
