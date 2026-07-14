Feature: Shareable wishlist management
  In order to support registered customers
  As an ecommerce system
  I want to allow managing and read-only sharing of the wishlist

  @wishlist @REQ_SCRUM-1 @TEST_SCRUM-15 @smoke
  Scenario: Adding and removing a product from the wishlist as an authenticated customer
    Given an authenticated customer
    And the customer's wishlist is empty
    When the customer adds product "SF-001" to the wishlist
    Then the customer's wishlist contains product "SF-001"
    When the customer removes product "SF-001" from the wishlist
    Then the customer's wishlist does not contain product "SF-001"

  @wishlist @REQ_SCRUM-1 @TEST_SCRUM-12 @smoke
  Scenario: Read-only viewing of a shared wishlist
    Given an authenticated customer with product "SF-002" in the wishlist
    And the customer has generated a public link for the wishlist
    When a visitor opens the wishlist's public link
    Then the visitor sees product "SF-002" in the wishlist
    And the visitor cannot modify the wishlist

  @wishlist @REQ_SCRUM-1 @TEST_SCRUM-11 @regression
  Scenario: Attempt to modify the wishlist as an unauthenticated user
    Given an unauthenticated user
    When the user tries to add product "SF-003" to the wishlist
    Then the user is redirected to the authentication system
    And product "SF-003" is not added to the wishlist

  # TODO: clarify with the PO whether the three cases should have distinct messages: currently the backend responds with a single error.
  @wishlist @REQ_SCRUM-1 @TEST_SCRUM-17 @regression
  Scenario: Opening a non-existent wishlist link
    Given a visitor
    When the visitor opens a "non-existent" wishlist link
    Then the system shows the error "Shared wishlist not found"
    And no wishlist product is shown

  @wishlist @REQ_SCRUM-1 @TEST_SCRUM-16 @regression
  Scenario: Opening a malformed wishlist link
    Given a visitor
    When the visitor opens a "malformed" wishlist link
    Then the system shows the error "Shared wishlist not found"
    And no wishlist product is shown

  @wishlist @REQ_SCRUM-1 @TEST_SCRUM-13 @regression
  Scenario: Opening a revoked wishlist link
    Given a visitor
    When the visitor opens a "revoked" wishlist link
    Then the system shows the error "Shared wishlist not found"
    And no wishlist product is shown

  @wishlist @REQ_SCRUM-1 @TEST_SCRUM-14 @regression
  Scenario: Viewing an empty shared wishlist
    Given an authenticated customer with an empty wishlist
    And the customer has generated a public link for the wishlist
    When a visitor opens the wishlist's public link
    Then the wishlist page loads without errors
    And the wishlist empty state is shown
