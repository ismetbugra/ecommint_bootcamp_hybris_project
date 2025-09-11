/*
 * ----------------------------------------------------------------
 * --- WARNING: THIS FILE IS GENERATED AND WILL BE OVERWRITTEN! ---
 * --- Generated at Sep 11, 2025, 5:57:42 PM                    ---
 * ----------------------------------------------------------------
 */
package com.bookstore.core.jalo;

import com.bookstore.core.constants.BookstorecoreConstants;
import com.bookstore.core.jalo.Author;
import de.hybris.platform.directpersistence.annotation.SLDSafe;
import de.hybris.platform.jalo.GenericItem;
import de.hybris.platform.jalo.Item;
import de.hybris.platform.jalo.Item.AttributeMode;
import de.hybris.platform.jalo.JaloBusinessException;
import de.hybris.platform.jalo.SessionContext;
import de.hybris.platform.jalo.enumeration.EnumerationValue;
import de.hybris.platform.jalo.type.CollectionType;
import de.hybris.platform.jalo.type.ComposedType;
import de.hybris.platform.util.BidirectionalOneToManyHandler;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * Generated class for type Book.
 */
@SLDSafe
@SuppressWarnings({"unused","cast"})
public class Book extends GenericItem
{
	/** Qualifier of the <code>Book.title</code> attribute **/
	public static final String TITLE = "title";
	/** Qualifier of the <code>Book.isbn</code> attribute **/
	public static final String ISBN = "isbn";
	/** Qualifier of the <code>Book.pageCount</code> attribute **/
	public static final String PAGECOUNT = "pageCount";
	/** Qualifier of the <code>Book.publisher</code> attribute **/
	public static final String PUBLISHER = "publisher";
	/** Qualifier of the <code>Book.genre</code> attribute **/
	public static final String GENRE = "genre";
	/** Qualifier of the <code>Book.publicationDate</code> attribute **/
	public static final String PUBLICATIONDATE = "publicationDate";
	/** Qualifier of the <code>Book.author</code> attribute **/
	public static final String AUTHOR = "author";
	/**
	* {@link BidirectionalOneToManyHandler} for handling 1:n AUTHOR's relation attributes from 'one' side.
	**/
	protected static final BidirectionalOneToManyHandler<Book> AUTHORHANDLER = new BidirectionalOneToManyHandler<Book>(
	BookstorecoreConstants.TC.BOOK,
	false,
	"author",
	null,
	false,
	true,
	CollectionType.LIST
	);
	protected static final Map<String, AttributeMode> DEFAULT_INITIAL_ATTRIBUTES;
	static
	{
		final Map<String, AttributeMode> tmp = new HashMap<String, AttributeMode>();
		tmp.put(TITLE, AttributeMode.INITIAL);
		tmp.put(ISBN, AttributeMode.INITIAL);
		tmp.put(PAGECOUNT, AttributeMode.INITIAL);
		tmp.put(PUBLISHER, AttributeMode.INITIAL);
		tmp.put(GENRE, AttributeMode.INITIAL);
		tmp.put(PUBLICATIONDATE, AttributeMode.INITIAL);
		tmp.put(AUTHOR, AttributeMode.INITIAL);
		DEFAULT_INITIAL_ATTRIBUTES = Collections.unmodifiableMap(tmp);
	}
	@Override
	protected Map<String, AttributeMode> getDefaultAttributeModes()
	{
		return DEFAULT_INITIAL_ATTRIBUTES;
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.author</code> attribute.
	 * @return the author
	 */
	public Author getAuthor(final SessionContext ctx)
	{
		return (Author)getProperty( ctx, "author".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.author</code> attribute.
	 * @return the author
	 */
	public Author getAuthor()
	{
		return getAuthor( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.author</code> attribute. 
	 * @param value the author
	 */
	public void setAuthor(final SessionContext ctx, final Author value)
	{
		AUTHORHANDLER.addValue( ctx, value, this  );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.author</code> attribute. 
	 * @param value the author
	 */
	public void setAuthor(final Author value)
	{
		setAuthor( getSession().getSessionContext(), value );
	}
	
	@Override
	protected Item createItem(final SessionContext ctx, final ComposedType type, final ItemAttributeMap allAttributes) throws JaloBusinessException
	{
		AUTHORHANDLER.newInstance(ctx, allAttributes);
		return super.createItem( ctx, type, allAttributes );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.genre</code> attribute.
	 * @return the genre - Genre of the book
	 */
	public EnumerationValue getGenre(final SessionContext ctx)
	{
		return (EnumerationValue)getProperty( ctx, "genre".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.genre</code> attribute.
	 * @return the genre - Genre of the book
	 */
	public EnumerationValue getGenre()
	{
		return getGenre( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.genre</code> attribute. 
	 * @param value the genre - Genre of the book
	 */
	public void setGenre(final SessionContext ctx, final EnumerationValue value)
	{
		setProperty(ctx, "genre".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.genre</code> attribute. 
	 * @param value the genre - Genre of the book
	 */
	public void setGenre(final EnumerationValue value)
	{
		setGenre( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.isbn</code> attribute.
	 * @return the isbn - ISBN code
	 */
	public String getIsbn(final SessionContext ctx)
	{
		return (String)getProperty( ctx, "isbn".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.isbn</code> attribute.
	 * @return the isbn - ISBN code
	 */
	public String getIsbn()
	{
		return getIsbn( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.isbn</code> attribute. 
	 * @param value the isbn - ISBN code
	 */
	public void setIsbn(final SessionContext ctx, final String value)
	{
		setProperty(ctx, "isbn".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.isbn</code> attribute. 
	 * @param value the isbn - ISBN code
	 */
	public void setIsbn(final String value)
	{
		setIsbn( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.pageCount</code> attribute.
	 * @return the pageCount - Number of pages
	 */
	public Integer getPageCount(final SessionContext ctx)
	{
		return (Integer)getProperty( ctx, "pageCount".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.pageCount</code> attribute.
	 * @return the pageCount - Number of pages
	 */
	public Integer getPageCount()
	{
		return getPageCount( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.pageCount</code> attribute. 
	 * @return the pageCount - Number of pages
	 */
	public int getPageCountAsPrimitive(final SessionContext ctx)
	{
		Integer value = getPageCount( ctx );
		return value != null ? value.intValue() : 0;
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.pageCount</code> attribute. 
	 * @return the pageCount - Number of pages
	 */
	public int getPageCountAsPrimitive()
	{
		return getPageCountAsPrimitive( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.pageCount</code> attribute. 
	 * @param value the pageCount - Number of pages
	 */
	public void setPageCount(final SessionContext ctx, final Integer value)
	{
		setProperty(ctx, "pageCount".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.pageCount</code> attribute. 
	 * @param value the pageCount - Number of pages
	 */
	public void setPageCount(final Integer value)
	{
		setPageCount( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.pageCount</code> attribute. 
	 * @param value the pageCount - Number of pages
	 */
	public void setPageCount(final SessionContext ctx, final int value)
	{
		setPageCount( ctx,Integer.valueOf( value ) );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.pageCount</code> attribute. 
	 * @param value the pageCount - Number of pages
	 */
	public void setPageCount(final int value)
	{
		setPageCount( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.publicationDate</code> attribute.
	 * @return the publicationDate - Publication date of the book
	 */
	public Date getPublicationDate(final SessionContext ctx)
	{
		return (Date)getProperty( ctx, "publicationDate".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.publicationDate</code> attribute.
	 * @return the publicationDate - Publication date of the book
	 */
	public Date getPublicationDate()
	{
		return getPublicationDate( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.publicationDate</code> attribute. 
	 * @param value the publicationDate - Publication date of the book
	 */
	public void setPublicationDate(final SessionContext ctx, final Date value)
	{
		setProperty(ctx, "publicationDate".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.publicationDate</code> attribute. 
	 * @param value the publicationDate - Publication date of the book
	 */
	public void setPublicationDate(final Date value)
	{
		setPublicationDate( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.publisher</code> attribute.
	 * @return the publisher - Publisher of the book
	 */
	public String getPublisher(final SessionContext ctx)
	{
		return (String)getProperty( ctx, "publisher".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.publisher</code> attribute.
	 * @return the publisher - Publisher of the book
	 */
	public String getPublisher()
	{
		return getPublisher( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.publisher</code> attribute. 
	 * @param value the publisher - Publisher of the book
	 */
	public void setPublisher(final SessionContext ctx, final String value)
	{
		setProperty(ctx, "publisher".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.publisher</code> attribute. 
	 * @param value the publisher - Publisher of the book
	 */
	public void setPublisher(final String value)
	{
		setPublisher( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.title</code> attribute.
	 * @return the title - Title of the book
	 */
	public String getTitle(final SessionContext ctx)
	{
		return (String)getProperty( ctx, "title".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Book.title</code> attribute.
	 * @return the title - Title of the book
	 */
	public String getTitle()
	{
		return getTitle( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.title</code> attribute. 
	 * @param value the title - Title of the book
	 */
	public void setTitle(final SessionContext ctx, final String value)
	{
		setProperty(ctx, "title".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Book.title</code> attribute. 
	 * @param value the title - Title of the book
	 */
	public void setTitle(final String value)
	{
		setTitle( getSession().getSessionContext(), value );
	}
	
}
