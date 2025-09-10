/*
 * Copyright (c) 2023 SAP SE or an SAP affiliate company. All rights reserved
 */
package com.bookstore.backoffice.jalo;

import com.bookstore.backoffice.constants.BookstorebackofficeConstants;
import de.hybris.platform.jalo.JaloSession;
import de.hybris.platform.jalo.extension.ExtensionManager;

public class BookstorebackofficeManager extends GeneratedBookstorebackofficeManager
{
	public static final BookstorebackofficeManager getInstance()
	{
		ExtensionManager em = JaloSession.getCurrentSession().getExtensionManager();
		return (BookstorebackofficeManager) em.getExtension(BookstorebackofficeConstants.EXTENSIONNAME);
	}
	
}
