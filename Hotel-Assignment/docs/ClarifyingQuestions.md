Hotel Recommendation System

Part 1A - Clarifying Questions

1. How should the system handle hotels that have the same ScoreDelta, total price, distance, and review count? Is there any additional tie-breaker, or should the original order be maintained?

2. If hotel prices are available in different currencies (for example, INR and USD), should the system convert all prices to a common currency before comparing them? If yes, which exchange rate source should be used?

3. How should the overall score be calculated if a hotel has missing review scores, star ratings, or amenity information? Should missing values be treated as zero, ignored, or should the hotel be excluded from recommendations?

4. Which inventory source should the recommendation engine rely on if cached inventory and live inventory show different availability? Is there an acceptable threshold for stale inventory data?

5. If more than 10 hotels satisfy all recommendation rules, should only the top 10 be displayed, or should pagination or a "View More" option be available?

6. How is the amenity match percentage calculated? Should all amenities have equal weight, or are certain amenities considered more important than others?

7. If multiple records exist for the same hotel due to different room types or duplicate data, should they be merged into a single recommendation or displayed as separate entries?

8. Should the recommendation engine always use the total stay price for comparison, or are there any scenarios where nightly price should be used instead?