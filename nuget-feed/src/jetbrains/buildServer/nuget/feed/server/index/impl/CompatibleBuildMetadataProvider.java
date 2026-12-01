package jetbrains.buildServer.nuget.feed.server.index.impl;

import jetbrains.buildServer.serverSide.SBuild;
import jetbrains.buildServer.serverSide.metadata.BuildMetadataProvider;
import org.jetbrains.annotations.NotNull;

/**
 * Declares {@code isMetadataSupported} without {@code @Override}: the method exists in {@link BuildMetadataProvider} since 2027.1 only,
 * and Kotlin cannot declare it in a way that compiles against both older and newer TeamCity versions.
 */
public abstract class CompatibleBuildMetadataProvider implements BuildMetadataProvider {
  @SuppressWarnings("MissingOverrideAnnotation")
  public boolean isMetadataSupported(@NotNull SBuild build) {
    return true;
  }
}
