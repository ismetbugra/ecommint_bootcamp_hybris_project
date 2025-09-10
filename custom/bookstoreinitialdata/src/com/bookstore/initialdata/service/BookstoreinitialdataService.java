/*
 * Copyright (c) 2021 SAP SE or an SAP affiliate company. All rights reserved.
 */
package com.bookstore.initialdata.service;

public interface BookstoreinitialdataService
{
	String getHybrisLogoUrl(String logoCode);

	void createLogo(String logoCode);
}
