package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ChannelShare extends AndroidMessage<ChannelShare, Builder> {
    public static final ProtoAdapter<ChannelShare> ADAPTER = null;
    public static final Parcelable.Creator<ChannelShare> CREATOR = null;
    public static final String DEFAULT_CHANNEL_NAME = "";
    public static final String DEFAULT_COVER = "";
    public static final Boolean DEFAULT_IS_CAROUSEL = null;
    public static final Long DEFAULT_ONLINE_NUM = null;
    public static final Long DEFAULT_OWNER = null;
    public static final String DEFAULT_PLUGIN_PID = "";
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    public static final String DEFAULT_SONG_NAME = "";
    public static final String DEFAULT_SONG_NICK = "";
    public static final String DEFAULT_STREAM_INFO = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String channel_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_carousel;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long online_num;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long owner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String plugin_pid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer plugin_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String song_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String song_nick;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String stream_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> uids;

    public static final class Builder extends Message.Builder<ChannelShare, Builder> {
        public String channel_name;
        public String cover;
        public boolean is_carousel;
        public long online_num;
        public long owner;
        public String plugin_pid;
        public int plugin_type;
        public String song_name;
        public String song_nick;
        public String stream_info;
        public List<Long> uids;

        public Builder() {
            this.uids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ChannelShare build() {
            return new ChannelShare(this.channel_name, this.uids, Long.valueOf(this.online_num), Integer.valueOf(this.plugin_type), this.cover, this.song_name, this.song_nick, this.stream_info, this.plugin_pid, Long.valueOf(this.owner), Boolean.valueOf(this.is_carousel), super.buildUnknownFields());
        }

        public Builder channel_name(String r1) {
            this.channel_name = r1;
            return this;
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder is_carousel(Boolean r1) {
            this.is_carousel = r1.booleanValue();
            return this;
        }

        public Builder online_num(Long r3) {
            this.online_num = r3.longValue();
            return this;
        }

        public Builder owner(Long r3) {
            this.owner = r3.longValue();
            return this;
        }

        public Builder plugin_pid(String r1) {
            this.plugin_pid = r1;
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }

        public Builder song_name(String r1) {
            this.song_name = r1;
            return this;
        }

        public Builder song_nick(String r1) {
            this.song_nick = r1;
            return this;
        }

        public Builder stream_info(String r1) {
            this.stream_info = r1;
            return this;
        }

        public Builder uids(List<Long> r1) {
            Internal.checkElementsNotNull(r1);
            this.uids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ChannelShare> r0 = ProtoAdapter.newMessageAdapter(ChannelShare.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONLINE_NUM = 0L;
        DEFAULT_PLUGIN_TYPE = 0;
        DEFAULT_OWNER = 0L;
        DEFAULT_IS_CAROUSEL = Boolean.FALSE;
    }

    public ChannelShare(String r14, List<Long> r15, Long r16, Integer r17, String r18, String r19, String r20, String r21, String r22, Long r23, Boolean r24) {
        this(r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, ByteString.EMPTY);
    }

    public ChannelShare(String r2, List<Long> r3, Long r4, Integer r5, String r6, String r7, String r8, String r9, String r10, Long r11, Boolean r12, ByteString r13) {
        super(ADAPTER, r13);
        this.channel_name = r2;
        this.uids = Internal.immutableCopyOf("uids", r3);
        this.online_num = r4;
        this.plugin_type = r5;
        this.cover = r6;
        this.song_name = r7;
        this.song_nick = r8;
        this.stream_info = r9;
        this.plugin_pid = r10;
        this.owner = r11;
        this.is_carousel = r12;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ChannelShare) == true) goto L8;
        return false;
    L8:
        ChannelShare r6 = (ChannelShare) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L33:
        return false;
    L11:
        if (Internal.equals(this.channel_name, r6.channel_name) == false) goto L33;
        if (this.uids.equals(r6.uids) == false) goto L33;
        if (Internal.equals(this.online_num, r6.online_num) == false) goto L33;
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L33;
        if (Internal.equals(this.cover, r6.cover) == false) goto L33;
        if (Internal.equals(this.song_name, r6.song_name) == false) goto L33;
        if (Internal.equals(this.song_nick, r6.song_nick) == false) goto L33;
        if (Internal.equals(this.stream_info, r6.stream_info) == false) goto L33;
        if (Internal.equals(this.plugin_pid, r6.plugin_pid) == false) goto L33;
        if (Internal.equals(this.owner, r6.owner) == false) goto L33;
        if (Internal.equals(this.is_carousel, r6.is_carousel) == false) goto L33;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.channel_name;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.uids.hashCode()) * 37;
        Long r6 = this.online_num;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.plugin_type;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cover;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.song_name;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.song_nick;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.stream_info;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.plugin_pid;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.owner;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        Boolean r30 = this.is_carousel;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.channel_name = this.channel_name;
        r0.uids = Internal.copyOf(this.uids);
        r0.online_num = this.online_num.longValue();
        r0.plugin_type = this.plugin_type.intValue();
        r0.cover = this.cover;
        r0.song_name = this.song_name;
        r0.song_nick = this.song_nick;
        r0.stream_info = this.stream_info;
        r0.plugin_pid = this.plugin_pid;
        r0.owner = this.owner.longValue();
        r0.is_carousel = this.is_carousel.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
