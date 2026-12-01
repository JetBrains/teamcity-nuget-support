

package jetbrains.buildServer.nuget.feed.server;

import org.jetbrains.annotations.NotNull;

/**
 * NuGet feed constants.
 */
public class NuGetFeedConstants {
  public static final String PROP_NUGET_API_VERSION = "teamcity.nuget.api.version";
  public static final String PROP_NUGET_FEED_NEW_SERIALIZER = "teamcity.nuget.feed.new.serializer";
  public static final String PROP_NUGET_FEED_FILTER_TARGETFRAMEWORK = "teamcity.nuget.feed.filter.targetframework";
  public static final String PROP_NUGET_FEED_PUBLISH_PATH = "teamcity.nuget.feed.publish.path";
  public static final String PROP_NUGET_FEED_USE_CACHE = "teamcity.nuget.feed.use.cache";
  public static final String PROP_NUGET_FEED_CACHE_SIZE = "teamcity.nuget.feed.response.cache.size";
  public static final String PROP_NUGET_FEED_ENABLED = "teamcity.nuget.feed.enabled";
  public static final String PROP_NUGET_FEED_METADATA_ALWAYS_SUPPORTED = "teamcity.nuget.feed.metadata.always.supported";
  public static final String PROP_NUGET_FEED_CACHED_SERVLETS = "teamcity.nuget.feed.cached.servlets";
  public static final String PROP_NUGET_FEED_MAX_REQUESTS = "teamcity.nuget.feed.requests.maxRequests";
  public static final String PROP_NUGET_FEED_REQUEST_PENDING_PROCESSING_TIMEOUT = "teamcity.nuget.feed.requests.pending.processing.timeout";
  public static final String PROP_NUGET_FEED_ASYNC_REQUEST_QUEUE_CAPACITY = "teamcity.nuget.feed.async.request.queue.capacity";
  public static final String PROP_NUGET_FEED_ASYNC_REQUEST_ENABLED = "teamcity.nuget.feed.async.request.enabled";
  public static final String PROP_NUGET_FEED_ASYNC_REQUEST_TIMOEUT = "teamcity.nuget.feed.async.request.timeout";
  public static final String PROP_NUGET_FEED_ENABLE_CROSS_PROJECT_ACCESS = "teamcity.nuget.feed.cross.feed.access";

  public static final String NUGET_FEED_API_VERSION = "teamcity.nuget.feed.apiVersion";
  public static final int NUGET_FEED_PACKAGE_SIZE = 100;
  public static final int NUGET_FEED_MAX_REQUESTS = 20;
  public static final Long NUGET_FEED_REQUEST_PENDING_PROCESSING_TIMEOUT = 60L;
  public static final int NUGET_FEED_REQUEST_QUEUE_CAPACITY = 100;

  public static final String NUGET_INDEXER_TYPE = "NuGetPackagesIndexer";
  public static final String NUGET_INDEXER_FEED = "feed";

  public static final String NUGET_FEED_ASYNC_V3 = "nuget/v3/";
  public static final String NUGET_FEED_ASYNC_V3_PACKAGE_REGISTRATIONS = NUGET_FEED_ASYNC_V3 + "registrations";
  public static final String NUGET_FEED_ASYNC_V3_PACKAGE_SEARCH = NUGET_FEED_ASYNC_V3 + "search";
  public static final String NUGET_FEED_ASYNC_V3_PACKAGE_VERSIONS = NUGET_FEED_ASYNC_V3 + "versions";
  public static final String NUGET_FEED_ASYNC_V3_PACKAGE_CONTENT = NUGET_FEED_ASYNC_V3 + "content";
  public static final String NUGET_FEED_ASYNC_DATA_CONTEXT = "nuget.feed.json.data";

  @NotNull
  public String getFeed() {
      return NUGET_INDEXER_FEED;
  }
}
