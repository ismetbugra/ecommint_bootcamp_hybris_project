/*
 * ----------------------------------------------------------------
 * --- WARNING: THIS FILE IS GENERATED AND WILL BE OVERWRITTEN! ---
 * --- Generated at Sep 17, 2025, 2:53:02 PM                    ---
 * ----------------------------------------------------------------
 */
package com.bookstore.core.jalo;

import com.bookstore.core.constants.BookstorecoreConstants;
import com.bookstore.core.jalo.Author;
import com.bookstore.core.jalo.AuthorBooksViewCount;
import com.bookstore.core.jalo.Book;
import com.bookstore.core.jalo.PopularAuthor;
import com.bookstore.core.jalo.PopularAuthorsCronJob;
import de.hybris.platform.directpersistence.annotation.SLDSafe;
import de.hybris.platform.jalo.Item;
import de.hybris.platform.jalo.Item.AttributeMode;
import de.hybris.platform.jalo.JaloBusinessException;
import de.hybris.platform.jalo.JaloSession;
import de.hybris.platform.jalo.JaloSystemException;
import de.hybris.platform.jalo.SessionContext;
import de.hybris.platform.jalo.extension.Extension;
import de.hybris.platform.jalo.extension.ExtensionManager;
import de.hybris.platform.jalo.type.ComposedType;
import de.hybris.platform.jalo.type.JaloGenericCreationException;
import java.util.HashMap;
import java.util.Map;

/**
 * Generated class for type <code>BookstorecoreManager</code>.
 */
@SuppressWarnings({"unused","cast"})
@SLDSafe
public class BookstorecoreManager extends Extension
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
	
	public Author createAuthor(final SessionContext ctx, final Map attributeValues)
	{
		try
		{
			ComposedType type = getTenant().getJaloConnection().getTypeManager().getComposedType("Author");
			return (Author)type.newInstance( ctx, attributeValues );
		}
		catch( JaloGenericCreationException e)
		{
			final Throwable cause = e.getCause();
			throw (cause instanceof RuntimeException ?
			(RuntimeException)cause
			:
			new JaloSystemException( cause, cause.getMessage(), e.getErrorCode() ) );
		}
		catch( JaloBusinessException e )
		{
			throw new JaloSystemException( e ,"error creating Author : "+e.getMessage(), 0 );
		}
	}
	
	public Author createAuthor(final Map attributeValues)
	{
		return createAuthor( getSession().getSessionContext(), attributeValues );
	}
	
	public AuthorBooksViewCount createAuthorBooksViewCount(final SessionContext ctx, final Map attributeValues)
	{
		try
		{
			ComposedType type = getTenant().getJaloConnection().getTypeManager().getComposedType("AuthorBooksViewCount");
			return (AuthorBooksViewCount)type.newInstance( ctx, attributeValues );
		}
		catch( JaloGenericCreationException e)
		{
			final Throwable cause = e.getCause();
			throw (cause instanceof RuntimeException ?
			(RuntimeException)cause
			:
			new JaloSystemException( cause, cause.getMessage(), e.getErrorCode() ) );
		}
		catch( JaloBusinessException e )
		{
			throw new JaloSystemException( e ,"error creating AuthorBooksViewCount : "+e.getMessage(), 0 );
		}
	}
	
	public AuthorBooksViewCount createAuthorBooksViewCount(final Map attributeValues)
	{
		return createAuthorBooksViewCount( getSession().getSessionContext(), attributeValues );
	}
	
	public Book createBook(final SessionContext ctx, final Map attributeValues)
	{
		try
		{
			ComposedType type = getTenant().getJaloConnection().getTypeManager().getComposedType("Book");
			return (Book)type.newInstance( ctx, attributeValues );
		}
		catch( JaloGenericCreationException e)
		{
			final Throwable cause = e.getCause();
			throw (cause instanceof RuntimeException ?
			(RuntimeException)cause
			:
			new JaloSystemException( cause, cause.getMessage(), e.getErrorCode() ) );
		}
		catch( JaloBusinessException e )
		{
			throw new JaloSystemException( e ,"error creating Book : "+e.getMessage(), 0 );
		}
	}
	
	public Book createBook(final Map attributeValues)
	{
		return createBook( getSession().getSessionContext(), attributeValues );
	}
	
	public PopularAuthor createPopularAuthor(final SessionContext ctx, final Map attributeValues)
	{
		try
		{
			ComposedType type = getTenant().getJaloConnection().getTypeManager().getComposedType("PopularAuthor");
			return (PopularAuthor)type.newInstance( ctx, attributeValues );
		}
		catch( JaloGenericCreationException e)
		{
			final Throwable cause = e.getCause();
			throw (cause instanceof RuntimeException ?
			(RuntimeException)cause
			:
			new JaloSystemException( cause, cause.getMessage(), e.getErrorCode() ) );
		}
		catch( JaloBusinessException e )
		{
			throw new JaloSystemException( e ,"error creating PopularAuthor : "+e.getMessage(), 0 );
		}
	}
	
	public PopularAuthor createPopularAuthor(final Map attributeValues)
	{
		return createPopularAuthor( getSession().getSessionContext(), attributeValues );
	}
	
	public PopularAuthorsCronJob createPopularAuthorsCronJob(final SessionContext ctx, final Map attributeValues)
	{
		try
		{
			ComposedType type = getTenant().getJaloConnection().getTypeManager().getComposedType("PopularAuthorsCronJob");
			return (PopularAuthorsCronJob)type.newInstance( ctx, attributeValues );
		}
		catch( JaloGenericCreationException e)
		{
			final Throwable cause = e.getCause();
			throw (cause instanceof RuntimeException ?
			(RuntimeException)cause
			:
			new JaloSystemException( cause, cause.getMessage(), e.getErrorCode() ) );
		}
		catch( JaloBusinessException e )
		{
			throw new JaloSystemException( e ,"error creating PopularAuthorsCronJob : "+e.getMessage(), 0 );
		}
	}
	
	public PopularAuthorsCronJob createPopularAuthorsCronJob(final Map attributeValues)
	{
		return createPopularAuthorsCronJob( getSession().getSessionContext(), attributeValues );
	}
	
	public static final BookstorecoreManager getInstance()
	{
		ExtensionManager em = JaloSession.getCurrentSession().getExtensionManager();
		return (BookstorecoreManager) em.getExtension(BookstorecoreConstants.EXTENSIONNAME);
	}
	
	@Override
	public String getName()
	{
		return BookstorecoreConstants.EXTENSIONNAME;
	}
	
}
