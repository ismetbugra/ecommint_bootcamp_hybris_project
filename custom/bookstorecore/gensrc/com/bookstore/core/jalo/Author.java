/*
 * ----------------------------------------------------------------
 * --- WARNING: THIS FILE IS GENERATED AND WILL BE OVERWRITTEN! ---
 * --- Generated at Sep 13, 2025, 8:04:56 PM                    ---
 * ----------------------------------------------------------------
 */
package com.bookstore.core.jalo;

import com.bookstore.core.constants.BookstorecoreConstants;
import com.bookstore.core.jalo.Book;
import de.hybris.platform.directpersistence.annotation.SLDSafe;
import de.hybris.platform.jalo.GenericItem;
import de.hybris.platform.jalo.Item.AttributeMode;
import de.hybris.platform.jalo.SessionContext;
import de.hybris.platform.jalo.type.CollectionType;
import de.hybris.platform.util.OneToManyHandler;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Generated class for type Author.
 */
@SLDSafe
@SuppressWarnings({"unused","cast"})
public class Author extends GenericItem
{
	/** Qualifier of the <code>Author.name</code> attribute **/
	public static final String NAME = "name";
	/** Qualifier of the <code>Author.biography</code> attribute **/
	public static final String BIOGRAPHY = "biography";
	/** Qualifier of the <code>Author.books</code> attribute **/
	public static final String BOOKS = "books";
	/**
	* {@link OneToManyHandler} for handling 1:n BOOKS's relation attributes from 'many' side.
	**/
	protected static final OneToManyHandler<Book> BOOKSHANDLER = new OneToManyHandler<Book>(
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
		tmp.put(NAME, AttributeMode.INITIAL);
		tmp.put(BIOGRAPHY, AttributeMode.INITIAL);
		DEFAULT_INITIAL_ATTRIBUTES = Collections.unmodifiableMap(tmp);
	}
	@Override
	protected Map<String, AttributeMode> getDefaultAttributeModes()
	{
		return DEFAULT_INITIAL_ATTRIBUTES;
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Author.biography</code> attribute.
	 * @return the biography - Biography of the author
	 */
	public String getBiography(final SessionContext ctx)
	{
		return (String)getProperty( ctx, "biography".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Author.biography</code> attribute.
	 * @return the biography - Biography of the author
	 */
	public String getBiography()
	{
		return getBiography( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Author.biography</code> attribute. 
	 * @param value the biography - Biography of the author
	 */
	public void setBiography(final SessionContext ctx, final String value)
	{
		setProperty(ctx, "biography".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Author.biography</code> attribute. 
	 * @param value the biography - Biography of the author
	 */
	public void setBiography(final String value)
	{
		setBiography( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Author.books</code> attribute.
	 * @return the books
	 */
	public List<Book> getBooks(final SessionContext ctx)
	{
		return (List<Book>)BOOKSHANDLER.getValues( ctx, this );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Author.books</code> attribute.
	 * @return the books
	 */
	public List<Book> getBooks()
	{
		return getBooks( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Author.books</code> attribute. 
	 * @param value the books
	 */
	public void setBooks(final SessionContext ctx, final List<Book> value)
	{
		BOOKSHANDLER.setValues( ctx, this, value );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Author.books</code> attribute. 
	 * @param value the books
	 */
	public void setBooks(final List<Book> value)
	{
		setBooks( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Adds <code>value</code> to books. 
	 * @param value the item to add to books
	 */
	public void addToBooks(final SessionContext ctx, final Book value)
	{
		BOOKSHANDLER.addValue( ctx, this, value );
	}
	
	/**
	 * <i>Generated method</i> - Adds <code>value</code> to books. 
	 * @param value the item to add to books
	 */
	public void addToBooks(final Book value)
	{
		addToBooks( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Removes <code>value</code> from books. 
	 * @param value the item to remove from books
	 */
	public void removeFromBooks(final SessionContext ctx, final Book value)
	{
		BOOKSHANDLER.removeValue( ctx, this, value );
	}
	
	/**
	 * <i>Generated method</i> - Removes <code>value</code> from books. 
	 * @param value the item to remove from books
	 */
	public void removeFromBooks(final Book value)
	{
		removeFromBooks( getSession().getSessionContext(), value );
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Author.name</code> attribute.
	 * @return the name - Name of the author
	 */
	public String getName(final SessionContext ctx)
	{
		return (String)getProperty( ctx, "name".intern());
	}
	
	/**
	 * <i>Generated method</i> - Getter of the <code>Author.name</code> attribute.
	 * @return the name - Name of the author
	 */
	public String getName()
	{
		return getName( getSession().getSessionContext() );
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Author.name</code> attribute. 
	 * @param value the name - Name of the author
	 */
	public void setName(final SessionContext ctx, final String value)
	{
		setProperty(ctx, "name".intern(),value);
	}
	
	/**
	 * <i>Generated method</i> - Setter of the <code>Author.name</code> attribute. 
	 * @param value the name - Name of the author
	 */
	public void setName(final String value)
	{
		setName( getSession().getSessionContext(), value );
	}
	
}
