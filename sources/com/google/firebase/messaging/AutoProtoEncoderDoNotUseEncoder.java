package com.google.firebase.messaging;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.google.firebase.encoders.config.Configurator;
import com.google.firebase.encoders.config.EncoderConfig;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements Configurator {
    public static final Configurator CONFIG = null;

    private static final class MessagingClientEventEncoder implements ObjectEncoder<MessagingClientEvent> {
        private static final FieldDescriptor ANALYTICSLABEL_DESCRIPTOR = null;
        private static final FieldDescriptor BULKID_DESCRIPTOR = null;
        private static final FieldDescriptor CAMPAIGNID_DESCRIPTOR = null;
        private static final FieldDescriptor COLLAPSEKEY_DESCRIPTOR = null;
        private static final FieldDescriptor COMPOSERLABEL_DESCRIPTOR = null;
        private static final FieldDescriptor EVENT_DESCRIPTOR = null;
        static final MessagingClientEventEncoder INSTANCE = null;
        private static final FieldDescriptor INSTANCEID_DESCRIPTOR = null;
        private static final FieldDescriptor MESSAGEID_DESCRIPTOR = null;
        private static final FieldDescriptor MESSAGETYPE_DESCRIPTOR = null;
        private static final FieldDescriptor PACKAGENAME_DESCRIPTOR = null;
        private static final FieldDescriptor PRIORITY_DESCRIPTOR = null;
        private static final FieldDescriptor PROJECTNUMBER_DESCRIPTOR = null;
        private static final FieldDescriptor SDKPLATFORM_DESCRIPTOR = null;
        private static final FieldDescriptor TOPIC_DESCRIPTOR = null;
        private static final FieldDescriptor TTL_DESCRIPTOR = null;

        static {
            INSTANCE = new MessagingClientEventEncoder();
            PROJECTNUMBER_DESCRIPTOR = FieldDescriptor.builder("projectNumber").withProperty(AtProtobuf.builder().tag(1).build()).build();
            MESSAGEID_DESCRIPTOR = FieldDescriptor.builder("messageId").withProperty(AtProtobuf.builder().tag(2).build()).build();
            INSTANCEID_DESCRIPTOR = FieldDescriptor.builder("instanceId").withProperty(AtProtobuf.builder().tag(3).build()).build();
            MESSAGETYPE_DESCRIPTOR = FieldDescriptor.builder("messageType").withProperty(AtProtobuf.builder().tag(4).build()).build();
            SDKPLATFORM_DESCRIPTOR = FieldDescriptor.builder("sdkPlatform").withProperty(AtProtobuf.builder().tag(5).build()).build();
            PACKAGENAME_DESCRIPTOR = FieldDescriptor.builder("packageName").withProperty(AtProtobuf.builder().tag(6).build()).build();
            COLLAPSEKEY_DESCRIPTOR = FieldDescriptor.builder(RemoteMessageConst.COLLAPSE_KEY).withProperty(AtProtobuf.builder().tag(7).build()).build();
            PRIORITY_DESCRIPTOR = FieldDescriptor.builder(RemoteMessageConst.Notification.PRIORITY).withProperty(AtProtobuf.builder().tag(8).build()).build();
            TTL_DESCRIPTOR = FieldDescriptor.builder(RemoteMessageConst.TTL).withProperty(AtProtobuf.builder().tag(9).build()).build();
            TOPIC_DESCRIPTOR = FieldDescriptor.builder("topic").withProperty(AtProtobuf.builder().tag(10).build()).build();
            BULKID_DESCRIPTOR = FieldDescriptor.builder("bulkId").withProperty(AtProtobuf.builder().tag(11).build()).build();
            EVENT_DESCRIPTOR = FieldDescriptor.builder("event").withProperty(AtProtobuf.builder().tag(12).build()).build();
            ANALYTICSLABEL_DESCRIPTOR = FieldDescriptor.builder("analyticsLabel").withProperty(AtProtobuf.builder().tag(13).build()).build();
            CAMPAIGNID_DESCRIPTOR = FieldDescriptor.builder("campaignId").withProperty(AtProtobuf.builder().tag(14).build()).build();
            COMPOSERLABEL_DESCRIPTOR = FieldDescriptor.builder("composerLabel").withProperty(AtProtobuf.builder().tag(15).build()).build();
        }

        private MessagingClientEventEncoder() {
        }

        public void encode(MessagingClientEvent r4, ObjectEncoderContext r5) throws IOException {
            r5.add(PROJECTNUMBER_DESCRIPTOR, r4.getProjectNumber());
            r5.add(MESSAGEID_DESCRIPTOR, r4.getMessageId());
            r5.add(INSTANCEID_DESCRIPTOR, r4.getInstanceId());
            r5.add(MESSAGETYPE_DESCRIPTOR, r4.getMessageType());
            r5.add(SDKPLATFORM_DESCRIPTOR, r4.getSdkPlatform());
            r5.add(PACKAGENAME_DESCRIPTOR, r4.getPackageName());
            r5.add(COLLAPSEKEY_DESCRIPTOR, r4.getCollapseKey());
            r5.add(PRIORITY_DESCRIPTOR, r4.getPriority());
            r5.add(TTL_DESCRIPTOR, r4.getTtl());
            r5.add(TOPIC_DESCRIPTOR, r4.getTopic());
            r5.add(BULKID_DESCRIPTOR, r4.getBulkId());
            r5.add(EVENT_DESCRIPTOR, r4.getEvent());
            r5.add(ANALYTICSLABEL_DESCRIPTOR, r4.getAnalyticsLabel());
            r5.add(CAMPAIGNID_DESCRIPTOR, r4.getCampaignId());
            r5.add(COMPOSERLABEL_DESCRIPTOR, r4.getComposerLabel());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((MessagingClientEvent) r1, r2);
        }
    }

    private static final class MessagingClientEventExtensionEncoder implements ObjectEncoder<MessagingClientEventExtension> {
        static final MessagingClientEventExtensionEncoder INSTANCE = null;
        private static final FieldDescriptor MESSAGINGCLIENTEVENT_DESCRIPTOR = null;

        static {
            INSTANCE = new MessagingClientEventExtensionEncoder();
            MESSAGINGCLIENTEVENT_DESCRIPTOR = FieldDescriptor.builder("messagingClientEvent").withProperty(AtProtobuf.builder().tag(1).build()).build();
        }

        private MessagingClientEventExtensionEncoder() {
        }

        public void encode(MessagingClientEventExtension r2, ObjectEncoderContext r3) throws IOException {
            r3.add(MESSAGINGCLIENTEVENT_DESCRIPTOR, r2.getMessagingClientEventInternal());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((MessagingClientEventExtension) r1, r2);
        }
    }

    private static final class ProtoEncoderDoNotUseEncoder implements ObjectEncoder<ProtoEncoderDoNotUse> {
        static final ProtoEncoderDoNotUseEncoder INSTANCE = null;
        private static final FieldDescriptor MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR = null;

        static {
            INSTANCE = new ProtoEncoderDoNotUseEncoder();
            MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR = FieldDescriptor.of("messagingClientEventExtension");
        }

        private ProtoEncoderDoNotUseEncoder() {
        }

        public void encode(ProtoEncoderDoNotUse r2, ObjectEncoderContext r3) throws IOException {
            r3.add(MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR, r2.getMessagingClientEventExtension());
        }

        @Override // com.google.firebase.encoders.ObjectEncoder, com.google.firebase.encoders.Encoder
        public /* bridge */ /* synthetic */ void encode(Object r1, ObjectEncoderContext r2) throws IOException {
            encode((ProtoEncoderDoNotUse) r1, r2);
        }
    }

    static {
        CONFIG = new AutoProtoEncoderDoNotUseEncoder();
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // com.google.firebase.encoders.config.Configurator
    public void configure(EncoderConfig<?> r3) {
        r3.registerEncoder(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.INSTANCE);
        r3.registerEncoder(MessagingClientEventExtension.class, MessagingClientEventExtensionEncoder.INSTANCE);
        r3.registerEncoder(MessagingClientEvent.class, MessagingClientEventEncoder.INSTANCE);
    }
}
