/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package com.bookstore.facades.setup;

import static com.bookstore.facades.constants.BookstorefacadesConstants.PLATFORM_LOGO_CODE;

import de.hybris.platform.core.initialization.SystemSetup;

import java.io.InputStream;

import com.bookstore.facades.constants.BookstorefacadesConstants;
import com.bookstore.facades.service.BookstorefacadesService;


@SystemSetup(extension = BookstorefacadesConstants.EXTENSIONNAME)
public class BookstorefacadesSystemSetup
{
	private final BookstorefacadesService bookstorefacadesService;

	public BookstorefacadesSystemSetup(final BookstorefacadesService bookstorefacadesService)
	{
		this.bookstorefacadesService = bookstorefacadesService;
	}

	@SystemSetup(process = SystemSetup.Process.ALL, type = SystemSetup.Type.ESSENTIAL)
	public void createEssentialData()
	{
		bookstorefacadesService.createLogo(PLATFORM_LOGO_CODE);
	}

	private InputStream getImageStream()
	{
		return BookstorefacadesSystemSetup.class.getResourceAsStream("/bookstorefacades/sap-hybris-platform.png");
	}
}
