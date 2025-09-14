/*
 * ----------------------------------------------------------------
 * --- WARNING: THIS FILE IS GENERATED AND WILL BE OVERWRITTEN! ---
<<<<<<< Updated upstream
 * --- Generated at Sep 8, 2025, 7:11:05 PM                     ---
=======
 * --- Generated at Sep 13, 2025, 8:04:56 PM                    ---
>>>>>>> Stashed changes
 * ----------------------------------------------------------------
 */
package com.bookstore.initialdata.jalo;

import com.bookstore.initialdata.constants.BookstoreinitialdataConstants;
import de.hybris.platform.directpersistence.annotation.SLDSafe;
import de.hybris.platform.jalo.Item;
import de.hybris.platform.jalo.Item.AttributeMode;
import de.hybris.platform.jalo.JaloSession;
import de.hybris.platform.jalo.extension.Extension;
import de.hybris.platform.jalo.extension.ExtensionManager;
import java.util.HashMap;
import java.util.Map;

/**
 * Generated class for type <code>BookstoreinitialdataManager</code>.
 */
@SuppressWarnings({"unused","cast"})
@SLDSafe
public class BookstoreinitialdataManager extends Extension
{
	protected static final Map<String, Map<String, AttributeMode>> DEFAULT_INITIAL_ATTRIBUTES;
	static
	{
		final Map<String, Map<String, AttributeMode>> ttmp = new HashMap();
		DEFAULT_INITIAL_ATTRIBUTES = ttmp;
	}
	@Override
	public Map<String, AttributeMode> getDefaultAttributeModes(final Class<? extends Item> itemClass)
	{
		Map<String, AttributeMode> ret = new HashMap<>();
		final Map<String, AttributeMode> attr = DEFAULT_INITIAL_ATTRIBUTES.get(itemClass.getName());
		if (attr != null)
		{
			ret.putAll(attr);
		}
		return ret;
	}
	
	public static final BookstoreinitialdataManager getInstance()
	{
		ExtensionManager em = JaloSession.getCurrentSession().getExtensionManager();
		return (BookstoreinitialdataManager) em.getExtension(BookstoreinitialdataConstants.EXTENSIONNAME);
	}
	
	@Override
	public String getName()
	{
		return BookstoreinitialdataConstants.EXTENSIONNAME;
	}
	
}
