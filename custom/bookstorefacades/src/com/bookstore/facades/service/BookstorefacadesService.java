/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package com.bookstore.facades.service;

public interface BookstorefacadesService
{
	String getHybrisLogoUrl(String logoCode);

	void createLogo(String logoCode);
}
