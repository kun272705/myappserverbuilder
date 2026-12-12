package com.mycompany.myappserver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;

public class MyChannelInitializer extends ChannelInitializer<SocketChannel> {

  static final Logger logger = LoggerFactory.getLogger(MyChannelInitializer.class);

  public MyChannelInitializer(String appRoot) {

  }

  @Override
  public void initChannel(SocketChannel socketChannel) throws Exception {

  }

}

