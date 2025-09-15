/*
 * ----------------------------------------------------------------
 * --- WARNING: THIS FILE IS GENERATED AND WILL BE OVERWRITTEN! ---
 * --- Generated at Sep 15, 2025, 3:45:04 PM                    ---
 * ----------------------------------------------------------------
 */
package com.bookstore.core.jalo;

import com.bookstore.core.jalo.Author;
import de.hybris.platform.directpersistence.annotation.SLDSafe;
import de.hybris.platform.jalo.GenericItem;
import de.hybris.platform.jalo.Item.AttributeMode;
import de.hybris.platform.jalo.SessionContext;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * Generated class for type AuthorBooksViewCount.
 */
@SLDSafe
@SuppressWarnings({"unused","cast"})
public class AuthorBooksViewCount extends GenericItem
{
	/** Qualifier of the <code>AuthorBooksViewCount.author</code> attribute **/
	public static final String AUTHOR = "author";
	/** Qualifier of the <code>AuthorBooksViewCount.viewCount</code> attribute **/
	public static final String VIEWCOUNT = "viewCount";
	protected static final Map<String, AttributeMode> DEFAULT_INITIAL_ATTRIBUTES;
	static
	{
		final Map<String, AttributeMode> tmp = new HashMap<String, AttributeMode>();
		tmp.put(AUTHOR, AttributeMode.INITIAL);
		tmp.put(VIEWCOUNT, AttributeMode.INITIAL);
		DEFAULT_INITIAL_ATTRIBUTES = Collections.unmodifiableMap(tmp);
	}
	@Override
	protected Map<String, AttributeMode> getDefaultAttributeModes()
	{
		return DEFAULT_INITIAL_ATTRIBUTES;
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>AuthorBooksViewCount.author</code> attribute.
	 * @return the author - Related author
	 */
	public Author getAuthor(final SessionContext ctx)
	{
		return (Author)getProperty( ctx, "author".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>AuthorBooksViewCount.author</code> attribute.
	 * @return the author - Related author
	 */
	public Author getAuthor()
	{
		return getAuthor( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>AuthorBooksViewCount.author</code> attribute. 
	 * @param value the author - Related author
	 */
	public void setAuthor(final SessionContext ctx, final Author value)
	{
		setProperty(ctx, "author".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>AuthorBooksViewCount.author</code> attribute. 
	 * @param value the author - Related author
	 */
	public void setAuthor(final Author value)
	{
		setAuthor( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>AuthorBooksViewCount.viewCount</code> attribute.
	 * @return the viewCount - How many times the author's books were viewed
	 */
	public Integer getViewCount(final SessionContext ctx)
	{
		return (Integer)getProperty( ctx, "viewCount".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>AuthorBooksViewCount.viewCount</code> attribute.
	 * @return the viewCount - How many times the author's books were viewed
	 */
	public Integer getViewCount()
	{
		return getViewCount( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>AuthorBooksViewCount.viewCount</code> attribute. 
	 * @return the viewCount - How many times the author's books were viewed
	 */
	public int getViewCountAsPrimitive(final SessionContext ctx)
	{
		Integer value = getViewCount( ctx );
		return value != null ? value.intValue() : 0;
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>AuthorBooksViewCount.viewCount</code> attribute. 
	 * @return the viewCount - How many times the author's books were viewed
	 */
	public int getViewCountAsPrimitive()
	{
		return getViewCountAsPrimitive( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>AuthorBooksViewCount.viewCount</code> attribute. 
	 * @param value the viewCount - How many times the author's books were viewed
	 */
	public void setViewCount(final SessionContext ctx, final Integer value)
	{
		setProperty(ctx, "viewCount".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>AuthorBooksViewCount.viewCount</code> attribute. 
	 * @param value the viewCount - How many times the author's books were viewed
	 */
	public void setViewCount(final Integer value)
	{
		setViewCount( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>AuthorBooksViewCount.viewCount</code> attribute. 
	 * @param value the viewCount - How many times the author's books were viewed
	 */
	public void setViewCount(final SessionContext ctx, final int value)
	{
		setViewCount( ctx,Integer.valueOf( value ) );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>AuthorBooksViewCount.viewCount</code> attribute. 
	 * @param value the viewCount - How many times the author's books were viewed
	 */
	public void setViewCount(final int value)
	{
		setViewCount( getSession().getSessionContext(), value );
	}
	
}
