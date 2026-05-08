
private static final Logger logger = LoggerFactory.getLogger(DocumentValidator.class);

public ValidationResult validate(Document doc) {
	try {
		// FIX: Handle expected validation failure without exception
		if (doc == null) {
			logger.warn("Validation failed: document is null");
			return ValidationResult.invalid("Document is null");
		}
		String content = doc.extractContent();
		// FIX: Handle empty/null content safely
		if (content == null || content.isEmpty()) {
			logger.warn("Validation failed: empty content");
			return ValidationResult.invalid("Empty content");
		}
		return runValidationRules(content);

	} catch (Exception e) {
		// FIX: Use logger instead of printStackTrace
		logger.error("Unexpected error during document validation", e);

		// FIX: Never return null because callers may dereference result
		return ValidationResult.invalid("Validation failed due to system error");
	}
}

public void validateBatch(List<Document> docs) {
	for (Document doc : docs) {
		try {
			ValidationResult r = validate(doc);
			// FIX: Prevent NullPointerException before calling isValid()
			if (r != null && r.isValid()) {
				saveResult(r);
			}
		} catch (Exception e) {
			// FIX: Do not silently swallow exceptions
			logger.error("Failed to validate document in batch", e);

		}
	}
}
