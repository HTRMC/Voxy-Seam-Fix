package me.cortex.voxy.client.core.rendering.util;

public abstract class AbstractUploadStream {
  public static AbstractUploadStream INSTANCE() {
    throw new UnsupportedOperationException();
  }

  public abstract long upload(IDeviceBuffer buffer, long offset, long size);

  public abstract void commit();
}
