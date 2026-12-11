package com.mycompany.myappserver;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;

public class MyChannelInitializer extends ChannelInitializer<SocketChannel> {

  String appRoot;

  public MyChannelInitializer(String appRoot) {

    this.appRoot = appRoot;

  }

  @Override
  public void initChannel(SocketChannel channel) throws Exception {

    ChannelPipeline pipeline = channel.pipeline();
  
  }

}

