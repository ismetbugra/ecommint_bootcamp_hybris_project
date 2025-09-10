/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package com.bookstore.core.setup;

import static com.bookstore.core.constants.BookstorecoreConstants.PLATFORM_LOGO_CODE;

import de.hybris.platform.core.initialization.SystemSetup;

import java.io.InputStream;

import com.bookstore.core.constants.BookstorecoreConstants;
import com.bookstore.core.service.BookstorecoreService;


@SystemSetup(extension = BookstorecoreConstants.EXTENSIONNAME)
public class BookstorecoreSystemSetup
{
	private final BookstorecoreService bookstorecoreService;

	public BookstorecoreSystemSetup(final BookstorecoreService bookstorecoreService)
	{
		this.bookstorecoreService = bookstorecoreService;
	}

	@SystemSetup(process = SystemSetup.Process.ALL, type = SystemSetup.Type.ESSENTIAL)
	public void createEssentialData()
	{
		bookstorecoreService.createLogo(PLATFORM_LOGO_CODE);
	}

	private InputStream getImageStream()
	{
		return BookstorecoreSystemSetup.class.getResourceAsStream("/bookstorecore/sap-hybris-platform.png");
	}
}
