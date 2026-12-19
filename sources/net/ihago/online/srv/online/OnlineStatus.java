package net.ihago.online.srv.online;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class OnlineStatus extends AndroidMessage<OnlineStatus, Builder> {
    public static final ProtoAdapter<OnlineStatus> ADAPTER = null;
    public static final Parcelable.Creator<OnlineStatus> CREATOR = null;
    public static final Boolean DEFAULT_BACKGROUND = null;
    public static final Integer DEFAULT_CHANNEL_ENTER_MODE = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_GID = "";
    public static final Boolean DEFAULT_INGAME = null;
    public static final Boolean DEFAULT_INROOM = null;
    public static final Boolean DEFAULT_ONLINE = null;
    public static final String DEFAULT_PLUGIN = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean background;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public final Integer channel_enter_mode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String gid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean ingame;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 5)
    public final Boolean inroom;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean online;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String plugin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<OnlineStatus, Builder> {
        public boolean background;
        public int channel_enter_mode;
        public String cid;
        public String gid;
        public boolean ingame;
        public boolean inroom;
        public boolean online;
        public String plugin;
        public long uid;

        public Builder() {
        }

        public Builder background(Boolean r1) {
            this.background = r1.booleanValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public OnlineStatus build() {
            return new OnlineStatus(Long.valueOf(this.uid), Boolean.valueOf(this.online), Boolean.valueOf(this.background), Boolean.valueOf(this.ingame), Boolean.valueOf(this.inroom), this.gid, this.cid, this.plugin, Integer.valueOf(this.channel_enter_mode), super.buildUnknownFields());
        }

        public Builder channel_enter_mode(Integer r1) {
            this.channel_enter_mode = r1.intValue();
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder gid(String r1) {
            this.gid = r1;
            return this;
        }

        public Builder ingame(Boolean r1) {
            this.ingame = r1.booleanValue();
            return this;
        }

        public Builder inroom(Boolean r1) {
            this.inroom = r1.booleanValue();
            return this;
        }

        public Builder online(Boolean r1) {
            this.online = r1.booleanValue();
            return this;
        }

        public Builder plugin(String r1) {
            this.plugin = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<OnlineStatus> r0 = ProtoAdapter.newMessageAdapter(OnlineStatus.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        Boolean r1 = Boolean.FALSE;
        DEFAULT_ONLINE = r1;
        DEFAULT_BACKGROUND = r1;
        DEFAULT_INGAME = r1;
        DEFAULT_INROOM = r1;
        DEFAULT_CHANNEL_ENTER_MODE = 0;
    }

    public OnlineStatus(Long r12, Boolean r13, Boolean r14, Boolean r15, Boolean r16, String r17, String r18, String r19, Integer r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public OnlineStatus(Long r2, Boolean r3, Boolean r4, Boolean r5, Boolean r6, String r7, String r8, String r9, Integer r10, ByteString r11) {
        super(ADAPTER, r11);
        this.uid = r2;
        this.online = r3;
        this.background = r4;
        this.ingame = r5;
        this.inroom = r6;
        this.gid = r7;
        this.cid = r8;
        this.plugin = r9;
        this.channel_enter_mode = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof OnlineStatus) == true) goto L8;
        return false;
    L8:
        OnlineStatus r6 = (OnlineStatus) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L29;
        if (Internal.equals(this.online, r6.online) == false) goto L29;
        if (Internal.equals(this.background, r6.background) == false) goto L29;
        if (Internal.equals(this.ingame, r6.ingame) == false) goto L29;
        if (Internal.equals(this.inroom, r6.inroom) == false) goto L29;
        if (Internal.equals(this.gid, r6.gid) == false) goto L29;
        if (Internal.equals(this.cid, r6.cid) == false) goto L29;
        if (Internal.equals(this.plugin, r6.plugin) == false) goto L29;
        if (Internal.equals(this.channel_enter_mode, r6.channel_enter_mode) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.online;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.background;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.ingame;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Boolean r15 = this.inroom;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.gid;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.cid;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.plugin;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Integer r27 = this.channel_enter_mode;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.online = this.online.booleanValue();
        r0.background = this.background.booleanValue();
        r0.ingame = this.ingame.booleanValue();
        r0.inroom = this.inroom.booleanValue();
        r0.gid = this.gid;
        r0.cid = this.cid;
        r0.plugin = this.plugin;
        r0.channel_enter_mode = this.channel_enter_mode.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
