package com.bookstore.core.event;

import de.hybris.platform.servicelayer.event.events.AbstractEvent;

public class AuthorBooksViewedEvent extends AbstractEvent {
    private final String authorName;

    public AuthorBooksViewedEvent(final String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorName() {
        return authorName;
    }
}