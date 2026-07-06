Boundary Cases (6)
TC-01
Title: Verify a hotel exactly 5 km away is included in recommendations
Preconditions/Data setup: Selected hotel = Skyline Business Hotel, total price ₹21,000, score 8.3. Candidate hotel distance = 5.000 km, total price ₹20,000, higher score than selected, inventory_available = 5.
Steps:

Select Skyline Business Hotel for given stay dates.
Trigger recommendation search.
View the returned recommendation list.
Expected Result: Candidate hotel appears in the list — 5 km is the inclusive upper limit of the allowed radius.

TC-02
Title: Verify a hotel 5.01 km away is excluded from recommendations
Preconditions/Data setup: Candidate hotel distance = 5.01 km, cheaper than selected, better score, inventory available.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Check whether the candidate hotel appears in results.
Expected Result: Candidate hotel does not appear — distance exceeds the 5 km limit.

TC-03
Title: Verify a candidate priced exactly ₹1 less than the selected hotel is recommended
Preconditions/Data setup: Selected hotel total price = ₹21,000. Candidate total price = ₹20,999. Candidate score higher than selected.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Check candidate hotel in results.
Expected Result: Candidate hotel is recommended — satisfies candidate_total_price < selected_total_price.

TC-04
Title: Verify a candidate with the same total price as the selected hotel is excluded
Preconditions/Data setup: Selected hotel total price = ₹21,000. Candidate total price = ₹21,000. Candidate score higher than selected.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Search for the candidate hotel in the result list.
Expected Result: Candidate hotel is excluded — the "cheaper" rule uses strict <, not ≤, so equal price fails.

TC-05
Title: Verify a candidate with the same computed score as the selected hotel is excluded
Preconditions/Data setup: Selected hotel score = 8.20 (computed via 0.5×review_score + 0.3×star_rating + 0.2×amenity_match_percent). Candidate hotel score = 8.20 (identical, via same formula). Candidate price is cheaper than selected.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Search for the candidate hotel in the result list.
Expected Result: Candidate hotel is excluded — the "better" rule uses strict >, not ≥, so an equal score fails even though price is cheaper.

TC-06
Title: Verify a hotel with only 1 room available is still recommended
Preconditions/Data setup: Candidate hotel inventory_available = 1. Cheaper than selected. Better score. Distance within 5 km.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Check candidate hotel in results.
Expected Result: Candidate hotel is recommended — only inventory_available = 0 is defined as sold out; 1 is valid.

----------------------------------------------------------------

Negative Cases (6)
TC-07
Title: Verify the selected hotel never appears in its own recommendation list
Preconditions/Data setup: Skyline Business Hotel is selected as the base hotel, and the same hotel ID also exists in the general searchable hotel inventory (e.g., due to indexing/duplication).
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Scan the full result list for the selected hotel's ID/name.
Expected Result: Skyline Business Hotel does not appear anywhere in its own recommendation results, regardless of price or score comparisons.

TC-08
Title: Verify an inactive hotel is excluded even if it otherwise qualifies
Preconditions/Data setup: Candidate hotel is cheaper, has a better score, is within 5 km, has inventory available, but is_active = false.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Check candidate hotel in results.
Expected Result: Candidate hotel is excluded — inactive status overrides all other qualifying attributes.

TC-09
Title: Verify a sold-out hotel is excluded even if it is cheaper and better
Preconditions/Data setup: Candidate hotel inventory_available = 0, cheaper than selected, better score, within 5 km.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Check candidate hotel in results.
Expected Result: Candidate hotel is excluded entirely — not shown even as a disabled/greyed-out entry.

TC-10
Title: Verify a hotel that is cheaper but not better in score is excluded
Preconditions/Data setup: Candidate hotel total_price < selected total_price. Candidate score ≤ selected score.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Check candidate hotel in results.
Expected Result: Candidate hotel is excluded — the rule requires cheaper AND better; being cheaper alone is not sufficient.

TC-11
Title: Verify a hotel that is better but not cheaper is excluded
Preconditions/Data setup: Candidate hotel score > selected score. Candidate total_price ≥ selected total_price.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Check candidate hotel in results.
Expected Result: Candidate hotel is excluded — being better alone, without being cheaper, does not satisfy the rule.

TC-12
Title: Verify a hotel with missing price data is excluded
Preconditions/Data setup: Candidate hotel has a null/missing total_price field. All other fields (score, distance, inventory) qualify.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Check candidate hotel in results.
Expected Result: Candidate hotel is excluded from comparison. System must not default missing price to ₹0, which would incorrectly make it always appear cheaper.


--------------------------------------------------------------------------------

Ranking / Sorting Correctness (4)
TC-13
Title: Verify hotels are sorted by highest ScoreDelta first
Preconditions/Data setup: Hotel A: ScoreDelta = 1.5, total_price = ₹9,000. Hotel B: ScoreDelta = 0.8, total_price = ₹7,000. Both qualify on all filters.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Observe the order of Hotel A and Hotel B in the result list.
Expected Result: Hotel A ranks above Hotel B, even though Hotel B is cheaper — ScoreDelta is the primary sort key.

TC-14
Title: Verify hotels with equal ScoreDelta are sorted by lowest total price
Preconditions/Data setup: Hotel A and Hotel B have identical ScoreDelta = 1.0. Hotel A total_price = ₹8,000. Hotel B total_price = ₹8,500.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Observe the order of Hotel A and Hotel B.
Expected Result: Hotel A ranks above Hotel B — lower price wins the first tiebreak.

TC-15
Title: Verify hotels with equal ScoreDelta and price are sorted by lowest distance
Preconditions/Data setup: Hotel A and Hotel B have identical ScoreDelta and total_price. Hotel A distance = 1.2 km. Hotel B distance = 3.5 km.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Observe the order of Hotel A and Hotel B.
Expected Result: Hotel A ranks above Hotel B — shorter distance wins the second tiebreak.

TC-16
Title: Verify hotels with equal ScoreDelta, price, and distance are sorted by highest review count
Preconditions/Data setup: Hotel A and Hotel B identical on ScoreDelta, total_price, and distance. Hotel A review_count = 1,200. Hotel B review_count = 400.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Observe the order of Hotel A and Hotel B.
Expected Result: Hotel A ranks above Hotel B — higher review count wins the final tiebreak.



------------------------------------------------------------------------------------------------

Data Correctness (4)
TC-17
Title: Verify total price equals nightly price multiplied by number of nights
Preconditions/Data setup: Stay duration = 3 nights. Candidate hotel nightly_price = ₹2,500.
Steps:

Select Skyline Business Hotel for a 3-night stay.
Trigger recommendation search.
Check the total_price displayed for the candidate hotel.
Expected Result: Displayed total_price = ₹7,500 (2,500 × 3). Any mismatch indicates a stale or incorrectly derived price field.

TC-18
Title: Verify hotels with mismatched currencies are handled correctly
Preconditions/Data setup: Selected hotel price stored in INR. A candidate hotel's price is stored in USD due to a data source inconsistency.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search across the mixed-currency inventory.
Check whether the USD-priced hotel is compared correctly against the INR selected hotel.
Expected Result: System converts to a common currency before comparing candidate_total_price < selected_total_price. A raw numeric comparison across currencies (e.g., treating $120 as less than ₹9,000 without conversion) must be flagged as a defect.

TC-19
Title: Verify hotels with stale inventory data are not recommended
Preconditions/Data setup: Cached/indexed data shows candidate hotel as available, but the live inventory feed shows inventory_available = 0 at the time of the query.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search at the moment of the cache/live data discrepancy.
Check whether the candidate hotel appears in results.
Expected Result: Candidate hotel is excluded — system reflects live/current availability, not stale cached data.

TC-20
Title: Verify score calculation when amenity data is missing or incomplete
Preconditions/Data setup: Candidate hotel has a null/empty amenities list. Selected hotel has 5 amenities.
Steps:

Select Skyline Business Hotel.
Trigger recommendation search.
Check the computed score and "Why recommended" tags for the candidate hotel.
Expected Result: Missing amenities are treated as 0% amenity match (not an error, not defaulted to 100%). The Score formula still completes without crashing or nulling out. No amenity-based "Why recommended" tag is shown for this hotel, since there is no match data to support it.