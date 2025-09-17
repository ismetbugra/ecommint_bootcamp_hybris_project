/*
 * ----------------------------------------------------------------
 * --- WARNING: THIS FILE IS GENERATED AND WILL BE OVERWRITTEN! ---
 * --- Generated at Sep 17, 2025, 2:53:02 PM                    ---
 * ----------------------------------------------------------------
 */
package com.bookstore.core.jalo;

import com.bookstore.core.jalo.Author;
import de.hybris.platform.directpersistence.annotation.SLDSafe;
import de.hybris.platform.jalo.GenericItem;
import de.hybris.platform.jalo.Item.AttributeMode;
import de.hybris.platform.jalo.SessionContext;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Generated class for type PopularAuthor.
 */
@SLDSafe
@SuppressWarnings({"unused","cast"})
public class PopularAuthor extends GenericItem
{
	/** Qualifier of the <code>PopularAuthor.author</code> attribute **/
	public static final String AUTHOR = "author";
	/** Qualifier of the <code>PopularAuthor.viewCount</code> attribute **/
	public static final String VIEWCOUNT = "viewCount";
	/** Qualifier of the <code>PopularAuthor.recordDate</code> attribute **/
	public static final String RECORDDATE = "recordDate";
	protected static final Map<String, AttributeMode> DEFAULT_INITIAL_ATTRIBUTES;
	static
	{
		final Map<String, AttributeMode> tmp = new HashMap<String, AttributeMode>();
		tmp.put(AUTHOR, AttributeMode.INITIAL);
		tmp.put(VIEWCOUNT, AttributeMode.INITIAL);
		tmp.put(RECORDDATE, AttributeMode.INITIAL);
		DEFAULT_INITIAL_ATTRIBUTES = Collections.unmodifiableMap(tmp);
	}
	@Override
	protected Map<String, AttributeMode> getDefaultAttributeModes()
	{
		return DEFAULT_INITIAL_ATTRIBUTES;
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>PopularAuthor.author</code> attribute.
	 * @return the author - Related author
	 */
	public Author getAuthor(final SessionContext ctx)
	{
		return (Author)getProperty( ctx, "author".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>PopularAuthor.author</code> attribute.
	 * @return the author - Related author
	 */
	public Author getAuthor()
	{
		return getAuthor( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>PopularAuthor.author</code> attribute. 
	 * @param value the author - Related author
	 */
	public void setAuthor(final SessionContext ctx, final Author value)
	{
		setProperty(ctx, "author".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>PopularAuthor.author</code> attribute. 
	 * @param value the author - Related author
	 */
	public void setAuthor(final Author value)
	{
		setAuthor( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>PopularAuthor.recordDate</code> attribute.
	 * @return the recordDate - Date of record (for tracking when this snapshot was taken)
	 */
	public Date getRecordDate(final SessionContext ctx)
	{
		return (Date)getProperty( ctx, "recordDate".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>PopularAuthor.recordDate</code> attribute.
	 * @return the recordDate - Date of record (for tracking when this snapshot was taken)
	 */
	public Date getRecordDate()
	{
		return getRecordDate( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>PopularAuthor.recordDate</code> attribute. 
	 * @param value the recordDate - Date of record (for tracking when this snapshot was taken)
	 */
	public void setRecordDate(final SessionContext ctx, final Date value)
	{
		setProperty(ctx, "recordDate".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>PopularAuthor.recordDate</code> attribute. 
	 * @param value the recordDate - Date of record (for tracking when this snapshot was taken)
	 */
	public void setRecordDate(final Date value)
	{
		setRecordDate( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>PopularAuthor.viewCount</code> attribute.
	 * @return the viewCount - Number of views in the last week
	 */
	public Integer getViewCount(final SessionContext ctx)
	{
		return (Integer)getProperty( ctx, "viewCount".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>PopularAuthor.viewCount</code> attribute.
	 * @return the viewCount - Number of views in the last week
	 */
	public Integer getViewCount()
	{
		return getViewCount( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>PopularAuthor.viewCount</code> attribute. 
	 * @return the viewCount - Number of views in the last week
	 */
	public int getViewCountAsPrimitive(final SessionContext ctx)
	{
		Integer value = getViewCount( ctx );
		return value != null ? value.intValue() : 0;
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>PopularAuthor.viewCount</code> attribute. 
	 * @return the viewCount - Number of views in the last week
	 */
	public int getViewCountAsPrimitive()
	{
		return getViewCountAsPrimitive( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>PopularAuthor.viewCount</code> attribute. 
	 * @param value the viewCount - Number of views in the last week
	 */
	public void setViewCount(final SessionContext ctx, final Integer value)
	{
		setProperty(ctx, "viewCount".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>PopularAuthor.viewCount</code> attribute. 
	 * @param value the viewCount - Number of views in the last week
	 */
	public void setViewCount(final Integer value)
	{
		setViewCount( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>PopularAuthor.viewCount</code> attribute. 
	 * @param value the viewCount - Number of views in the last week
	 */
	public void setViewCount(final SessionContext ctx, final int value)
	{
		setViewCount( ctx,Integer.valueOf( value ) );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>PopularAuthor.viewCount</code> attribute. 
	 * @param value the viewCount - Number of views in the last week
	 */
	public void setViewCount(final int value)
	{
		setViewCount( getSession().getSessionContext(), value );
	}
	
}
