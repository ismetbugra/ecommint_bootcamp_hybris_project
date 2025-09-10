/*
 * Copyright (c) 2019 SAP SE or an SAP affiliate company. All rights reserved.
 */
package com.bookstore.fulfilmentprocess.jalo;

import de.hybris.platform.jalo.JaloSession;
import de.hybris.platform.jalo.extension.ExtensionManager;
import com.bookstore.fulfilmentprocess.constants.BookstorefulfilmentprocessConstants;

public class BookstorefulfilmentprocessManager extends GeneratedBookstorefulfilmentprocessManager
{
	public static final BookstorefulfilmentprocessManager getInstance()
	{
		ExtensionManager em = JaloSession.getCurrentSession().getExtensionManager();
		return (BookstorefulfilmentprocessManager) em.getExtension(BookstorefulfilmentprocessConstants.EXTENSIONNAME);
	}
	
}
