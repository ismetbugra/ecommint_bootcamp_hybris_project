/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package com.bookstore.initialdata.setup;

import static com.bookstore.initialdata.constants.BookstoreinitialdataConstants.PLATFORM_LOGO_CODE;

import de.hybris.platform.core.initialization.SystemSetup;

import java.io.InputStream;

import com.bookstore.initialdata.constants.BookstoreinitialdataConstants;
import com.bookstore.initialdata.service.BookstoreinitialdataService;


@SystemSetup(extension = BookstoreinitialdataConstants.EXTENSIONNAME)
public class BookstoreinitialdataSystemSetup
{
	private final BookstoreinitialdataService bookstoreinitialdataService;

	public BookstoreinitialdataSystemSetup(final BookstoreinitialdataService bookstoreinitialdataService)
	{
		this.bookstoreinitialdataService = bookstoreinitialdataService;
	}

	@SystemSetup(process = SystemSetup.Process.ALL, type = SystemSetup.Type.ESSENTIAL)
	public void createEssentialData()
	{
		bookstoreinitialdataService.createLogo(PLATFORM_LOGO_CODE);
	}

	private InputStream getImageStream()
	{
		return BookstoreinitialdataSystemSetup.class.getResourceAsStream("/bookstoreinitialdata/sap-hybris-platform.png");
	}
}
