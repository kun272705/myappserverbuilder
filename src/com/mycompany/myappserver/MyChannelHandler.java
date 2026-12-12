package com.mycompany.myappserver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.netty.buffer.Unpooled.copiedBuffer;
import static io.netty.buffer.Unpooled.unreleasableBuffer;
import static io.netty.handler.codec.http.HttpResponseStatus.OK;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandler.Sharable;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.http2.DefaultHttp2DataFrame;
import io.netty.handler.codec.http2.DefaultHttp2Headers;
import io.netty.handler.codec.http2.DefaultHttp2HeadersFrame;
import io.netty.handler.codec.http2.Http2DataFrame;
import io.netty.handler.codec.http2.Http2Headers;
import io.netty.handler.codec.http2.Http2HeadersFrame;
import io.netty.util.CharsetUtil;

public class MyChannelHandler extends ChannelDuplexHandler {

  static Logger logger = LoggerFactory.getLogger(MyChannelHandler.class);

  @Override
  public void channelRead(ChannelHandlerContext ctx, Object msg) throws Exception {

    Http2Headers headers = new DefaultHttp2Headers().status(OK.codeAsText());

    ByteBuf RESPONSE_BYTES = unreleasableBuffer(copiedBuffer("Hello, World!\n", CharsetUtil.UTF_8)).asReadOnly();
    ByteBuf content = ctx.alloc().buffer();
    content.writeBytes(RESPONSE_BYTES.duplicate());

    ctx.write(new DefaultHttp2HeadersFrame(headers));

    ctx.write(new DefaultHttp2DataFrame(content, true));

  }

}

