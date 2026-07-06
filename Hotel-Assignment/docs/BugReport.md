Hotel Recommendation System

Part 1B - Bug Report

Bug ID: BUG-001

Summary
Hotel located beyond the allowed 5 km radius is displayed in recommendations.

Severity
High

Priority
High

Preconditions
Selected Hotel:
Skyline Business Hotel
Total Price: ₹21,000

Steps to Reproduce

1. Select Skyline Business Hotel.
2. Generate hotel recommendations.
3. Observe the recommendation list.

Actual Result

Comet Residency is displayed with a distance of 5.8 km.

Expected Result

Hotels located more than 5 km away should not be displayed in the recommendation list.

------------------------------------------------------------

Bug ID: BUG-002

Summary
Review score exceeds the maximum allowed value.

Severity
High

Priority
Medium

Preconditions
Recommendation list is displayed.

Steps to Reproduce

1. Generate hotel recommendations.
2. Observe Nexus Park Hotel.

Actual Result

Review score is displayed as 10.8.

Expected Result

Review scores should be within the valid range (for example, 0 to 10).

------------------------------------------------------------

Bug ID: BUG-003

Summary
Hotel marked as "Cheaper" even though its price is higher than the selected hotel.

Severity
Critical

Priority
High

Preconditions
Selected Hotel Total Price = ₹21,000.

Steps to Reproduce

1. Generate hotel recommendations.
2. Observe Zenith Inn.

Actual Result

Total price is ₹22,400 and the Why Recommended tag displays "Cheaper".

Expected Result

The hotel should not be recommended as cheaper because its price is greater than the selected hotel.

------------------------------------------------------------

Bug ID: BUG-004

Summary
Currency inconsistency in recommendation list.

Severity
High

Priority
Medium

Preconditions
Recommendation list is displayed.

Steps to Reproduce

1. Generate hotel recommendations.
2. Observe Vertex Corporate Rooms.

Actual Result

Hotel price is displayed in USD ($18,900).

Expected Result

All hotel prices should be displayed and compared using the same currency or should be converted before comparison.

------------------------------------------------------------

Bug ID: BUG-005

Summary
Duplicate hotel appears in recommendation list.

Severity
Medium

Priority
Medium

Preconditions
Recommendation list is displayed.

Steps to Reproduce

1. Generate hotel recommendations.
2. Observe Rank 1 and Rank 9.

Actual Result

Orbit Executive Stay appears twice.

Expected Result

Each hotel should appear only once in the recommendation list.

------------------------------------------------------------

Bug ID: BUG-006

Summary
Selected hotel appears in its own recommendation list.

Severity
Critical

Priority
High

Preconditions
Skyline Business Hotel is selected.

Steps to Reproduce

1. Select Skyline Business Hotel.
2. Generate recommendations.
3. Observe Rank 10.

Actual Result

Skyline Business Hotel appears in the recommendation list.

Expected Result

The selected hotel should never appear in its own recommendations.

------------------------------------------------------------

Bug ID: BUG-007

Summary
Recommendation tag does not explain why Aurora Budget Plus is recommended.

Severity
Low

Priority
Low

Preconditions
Recommendation list is displayed.

Steps to Reproduce

1. Generate hotel recommendations.
2. Observe Aurora Budget Plus.

Actual Result

The tag only states "Breakfast included."

Expected Result

The recommendation tag should explain why the hotel qualifies (for example, cheaper, higher score, or better value) instead of showing only a general feature.

------------------------------------------------------------

Bug ID: BUG-008

Summary
Recommendation tag for Cobalt Stay does not justify recommendation criteria.

Severity
Low

Priority
Low

Preconditions
Recommendation list is displayed.

Steps to Reproduce

1. Generate hotel recommendations.
2. Observe Cobalt Stay.

Actual Result

The tag displays "Includes breakfast."

Expected Result

The recommendation tag should indicate the actual reason for recommendation, such as cheaper price, better score, or higher value.

------------------------------------------------------------

Bug ID: BUG-009

Summary
Ranking order cannot be verified because score calculation details are not available.

Severity
Medium

Priority
Medium

Preconditions
Recommendation list is displayed.

Steps to Reproduce

1. Generate recommendations.
2. Compare the ranking order.

Actual Result

The displayed ranking cannot be validated because the calculated recommendation score is not shown.

Expected Result

The ranking should follow the documented sorting rules or provide sufficient information to verify the order.