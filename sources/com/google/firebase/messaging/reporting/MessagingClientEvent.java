package com.google.firebase.messaging.reporting;

import com.google.firebase.encoders.proto.ProtoEnum;
import com.google.firebase.encoders.proto.Protobuf;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingClientEvent {
    private static final MessagingClientEvent DEFAULT_INSTANCE = null;
    private final String analytics_label_;
    private final long bulk_id_;
    private final long campaign_id_;
    private final String collapse_key_;
    private final String composer_label_;
    private final Event event_;
    private final String instance_id_;
    private final String message_id_;
    private final MessageType message_type_;
    private final String package_name_;
    private final int priority_;
    private final long project_number_;
    private final SDKPlatform sdk_platform_;
    private final String topic_;
    private final int ttl_;

    public static final class Builder {
        private String analytics_label_;
        private long bulk_id_;
        private long campaign_id_;
        private String collapse_key_;
        private String composer_label_;
        private Event event_;
        private String instance_id_;
        private String message_id_;
        private MessageType message_type_;
        private String package_name_;
        private int priority_;
        private long project_number_;
        private SDKPlatform sdk_platform_;
        private String topic_;
        private int ttl_;

        Builder() {
            this.message_id_ = "";
            this.instance_id_ = "";
            this.message_type_ = MessageType.UNKNOWN;
            this.sdk_platform_ = SDKPlatform.UNKNOWN_OS;
            this.package_name_ = "";
            this.collapse_key_ = "";
            this.topic_ = "";
            this.event_ = Event.UNKNOWN_EVENT;
            this.analytics_label_ = "";
            this.composer_label_ = "";
        }

        public MessagingClientEvent build() {
            return new MessagingClientEvent(this.project_number_, this.message_id_, this.instance_id_, this.message_type_, this.sdk_platform_, this.package_name_, this.collapse_key_, this.priority_, this.ttl_, this.topic_, this.bulk_id_, this.event_, this.analytics_label_, this.campaign_id_, this.composer_label_);
        }

        public Builder setAnalyticsLabel(String r1) {
            this.analytics_label_ = r1;
            return this;
        }

        public Builder setBulkId(long r1) {
            this.bulk_id_ = r1;
            return this;
        }

        public Builder setCampaignId(long r1) {
            this.campaign_id_ = r1;
            return this;
        }

        public Builder setCollapseKey(String r1) {
            this.collapse_key_ = r1;
            return this;
        }

        public Builder setComposerLabel(String r1) {
            this.composer_label_ = r1;
            return this;
        }

        public Builder setEvent(Event r1) {
            this.event_ = r1;
            return this;
        }

        public Builder setInstanceId(String r1) {
            this.instance_id_ = r1;
            return this;
        }

        public Builder setMessageId(String r1) {
            this.message_id_ = r1;
            return this;
        }

        public Builder setMessageType(MessageType r1) {
            this.message_type_ = r1;
            return this;
        }

        public Builder setPackageName(String r1) {
            this.package_name_ = r1;
            return this;
        }

        public Builder setPriority(int r1) {
            this.priority_ = r1;
            return this;
        }

        public Builder setProjectNumber(long r1) {
            this.project_number_ = r1;
            return this;
        }

        public Builder setSdkPlatform(SDKPlatform r1) {
            this.sdk_platform_ = r1;
            return this;
        }

        public Builder setTopic(String r1) {
            this.topic_ = r1;
            return this;
        }

        public Builder setTtl(int r1) {
            this.ttl_ = r1;
            return this;
        }
    }

    public static final enum Event extends Enum<Event> implements ProtoEnum {
        private static final /* synthetic */ Event[] $VALUES = null;
        public static final Event MESSAGE_DELIVERED = null;
        public static final Event MESSAGE_OPEN = null;
        public static final Event UNKNOWN_EVENT = null;
        private final int number_;

        static {
            Event r0 = new Event("UNKNOWN_EVENT", 0, 0);
            UNKNOWN_EVENT = r0;
            Event r1 = new Event("MESSAGE_DELIVERED", 1, 1);
            MESSAGE_DELIVERED = r1;
            Event r3 = new Event("MESSAGE_OPEN", 2, 2);
            MESSAGE_OPEN = r3;
            $VALUES = new Event[]{r0, r1, r3};
        }

        private Event(String r1, int r2, int r3) {
            super(r1, r2);
            this.number_ = r3;
        }

        public static Event valueOf(String r1) {
            return (Event) Enum.valueOf(Event.class, r1);
        }

        public static Event[] values() {
            return (Event[]) $VALUES.clone();
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.number_;
        }
    }

    public static final enum MessageType extends Enum<MessageType> implements ProtoEnum {
        private static final /* synthetic */ MessageType[] $VALUES = null;
        public static final MessageType DATA_MESSAGE = null;
        public static final MessageType DISPLAY_NOTIFICATION = null;
        public static final MessageType TOPIC = null;
        public static final MessageType UNKNOWN = null;
        private final int number_;

        static {
            MessageType r0 = new MessageType(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0, 0);
            UNKNOWN = r0;
            MessageType r1 = new MessageType("DATA_MESSAGE", 1, 1);
            DATA_MESSAGE = r1;
            MessageType r3 = new MessageType("TOPIC", 2, 2);
            TOPIC = r3;
            MessageType r5 = new MessageType("DISPLAY_NOTIFICATION", 3, 3);
            DISPLAY_NOTIFICATION = r5;
            $VALUES = new MessageType[]{r0, r1, r3, r5};
        }

        private MessageType(String r1, int r2, int r3) {
            super(r1, r2);
            this.number_ = r3;
        }

        public static MessageType valueOf(String r1) {
            return (MessageType) Enum.valueOf(MessageType.class, r1);
        }

        public static MessageType[] values() {
            return (MessageType[]) $VALUES.clone();
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.number_;
        }
    }

    public static final enum SDKPlatform extends Enum<SDKPlatform> implements ProtoEnum {
        private static final /* synthetic */ SDKPlatform[] $VALUES = null;
        public static final SDKPlatform ANDROID = null;
        public static final SDKPlatform IOS = null;
        public static final SDKPlatform UNKNOWN_OS = null;
        public static final SDKPlatform WEB = null;
        private final int number_;

        static {
            SDKPlatform r0 = new SDKPlatform("UNKNOWN_OS", 0, 0);
            UNKNOWN_OS = r0;
            SDKPlatform r1 = new SDKPlatform("ANDROID", 1, 1);
            ANDROID = r1;
            SDKPlatform r3 = new SDKPlatform("IOS", 2, 2);
            IOS = r3;
            SDKPlatform r5 = new SDKPlatform("WEB", 3, 3);
            WEB = r5;
            $VALUES = new SDKPlatform[]{r0, r1, r3, r5};
        }

        private SDKPlatform(String r1, int r2, int r3) {
            super(r1, r2);
            this.number_ = r3;
        }

        public static SDKPlatform valueOf(String r1) {
            return (SDKPlatform) Enum.valueOf(SDKPlatform.class, r1);
        }

        public static SDKPlatform[] values() {
            return (SDKPlatform[]) $VALUES.clone();
        }

        @Override // com.google.firebase.encoders.proto.ProtoEnum
        public int getNumber() {
            return this.number_;
        }
    }

    static {
        DEFAULT_INSTANCE = new Builder().build();
    }

    MessagingClientEvent(long r4, String r6, String r7, MessageType r8, SDKPlatform r9, String r10, String r11, int r12, int r13, String r14, long r15, Event r17, String r18, long r19, String r21) {
        this.project_number_ = r4;
        this.message_id_ = r6;
        this.instance_id_ = r7;
        this.message_type_ = r8;
        this.sdk_platform_ = r9;
        this.package_name_ = r10;
        this.collapse_key_ = r11;
        this.priority_ = r12;
        this.ttl_ = r13;
        this.topic_ = r14;
        this.bulk_id_ = r15;
        this.event_ = r17;
        this.analytics_label_ = r18;
        this.campaign_id_ = r19;
        this.composer_label_ = r21;
    }

    public static MessagingClientEvent getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    public static Builder newBuilder() {
        return new Builder();
    }

    @Protobuf(tag = 13)
    public String getAnalyticsLabel() {
        return this.analytics_label_;
    }

    @Protobuf(tag = 11)
    public long getBulkId() {
        return this.bulk_id_;
    }

    @Protobuf(tag = 14)
    public long getCampaignId() {
        return this.campaign_id_;
    }

    @Protobuf(tag = 7)
    public String getCollapseKey() {
        return this.collapse_key_;
    }

    @Protobuf(tag = 15)
    public String getComposerLabel() {
        return this.composer_label_;
    }

    @Protobuf(tag = 12)
    public Event getEvent() {
        return this.event_;
    }

    @Protobuf(tag = 3)
    public String getInstanceId() {
        return this.instance_id_;
    }

    @Protobuf(tag = 2)
    public String getMessageId() {
        return this.message_id_;
    }

    @Protobuf(tag = 4)
    public MessageType getMessageType() {
        return this.message_type_;
    }

    @Protobuf(tag = 6)
    public String getPackageName() {
        return this.package_name_;
    }

    @Protobuf(tag = 8)
    public int getPriority() {
        return this.priority_;
    }

    @Protobuf(tag = 1)
    public long getProjectNumber() {
        return this.project_number_;
    }

    @Protobuf(tag = 5)
    public SDKPlatform getSdkPlatform() {
        return this.sdk_platform_;
    }

    @Protobuf(tag = 10)
    public String getTopic() {
        return this.topic_;
    }

    @Protobuf(tag = 9)
    public int getTtl() {
        return this.ttl_;
    }
}
