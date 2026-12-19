package net.ihago.money.api.nobleprize;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ShoutMsgNotify extends AndroidMessage<ShoutMsgNotify, Builder> {
    public static final ProtoAdapter<ShoutMsgNotify> ADAPTER = null;
    public static final Parcelable.Creator<ShoutMsgNotify> CREATOR = null;
    public static final String DEFAULT_FONT_COLOR = "";
    public static final String DEFAULT_MSG = "";
    public static final String DEFAULT_POP_URL = "";
    public static final Long DEFAULT_PRIORITY = null;
    public static final Long DEFAULT_SENDER = null;
    public static final String DEFAULT_SENDER_AVATAR_URL = "";
    public static final Integer DEFAULT_SENDER_NOBLE_LV = null;
    public static final Integer DEFAULT_SENDER_VIP_LV = null;
    public static final String DEFAULT_SKIN_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.nobleprize.SimpleCardInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 30)
    public final List<SimpleCardInfo> card;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String pop_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long priority;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sender;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String sender_avatar_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer sender_noble_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer sender_vip_lv;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 21)
    public final String skin_url;

    public static final class Builder extends Message.Builder<ShoutMsgNotify, Builder> {
        public List<SimpleCardInfo> card;
        public String font_color;
        public String msg;
        public String pop_url;
        public long priority;
        public long sender;
        public String sender_avatar_url;
        public int sender_noble_lv;
        public int sender_vip_lv;
        public String skin_url;

        public Builder() {
            this.card = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ShoutMsgNotify build() {
            return new ShoutMsgNotify(Long.valueOf(this.sender), Integer.valueOf(this.sender_vip_lv), Integer.valueOf(this.sender_noble_lv), this.sender_avatar_url, this.msg, Long.valueOf(this.priority), this.pop_url, this.skin_url, this.font_color, this.card, super.buildUnknownFields());
        }

        public Builder card(List<SimpleCardInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.card = r1;
            return this;
        }

        public Builder font_color(String r1) {
            this.font_color = r1;
            return this;
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder pop_url(String r1) {
            this.pop_url = r1;
            return this;
        }

        public Builder priority(Long r3) {
            this.priority = r3.longValue();
            return this;
        }

        public Builder sender(Long r3) {
            this.sender = r3.longValue();
            return this;
        }

        public Builder sender_avatar_url(String r1) {
            this.sender_avatar_url = r1;
            return this;
        }

        public Builder sender_noble_lv(Integer r1) {
            this.sender_noble_lv = r1.intValue();
            return this;
        }

        public Builder sender_vip_lv(Integer r1) {
            this.sender_vip_lv = r1.intValue();
            return this;
        }

        public Builder skin_url(String r1) {
            this.skin_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ShoutMsgNotify> r0 = ProtoAdapter.newMessageAdapter(ShoutMsgNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SENDER = 0L;
        DEFAULT_SENDER_VIP_LV = 0;
        DEFAULT_SENDER_NOBLE_LV = 0;
        DEFAULT_PRIORITY = 0L;
    }

    public ShoutMsgNotify(Long r13, Integer r14, Integer r15, String r16, String r17, Long r18, String r19, String r20, String r21, List<SimpleCardInfo> r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public ShoutMsgNotify(Long r2, Integer r3, Integer r4, String r5, String r6, Long r7, String r8, String r9, String r10, List<SimpleCardInfo> r11, ByteString r12) {
        super(ADAPTER, r12);
        this.sender = r2;
        this.sender_vip_lv = r3;
        this.sender_noble_lv = r4;
        this.sender_avatar_url = r5;
        this.msg = r6;
        this.priority = r7;
        this.pop_url = r8;
        this.skin_url = r9;
        this.font_color = r10;
        this.card = Internal.immutableCopyOf("card", r11);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ShoutMsgNotify) == true) goto L8;
        return false;
    L8:
        ShoutMsgNotify r6 = (ShoutMsgNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.sender, r6.sender) == false) goto L31;
        if (Internal.equals(this.sender_vip_lv, r6.sender_vip_lv) == false) goto L31;
        if (Internal.equals(this.sender_noble_lv, r6.sender_noble_lv) == false) goto L31;
        if (Internal.equals(this.sender_avatar_url, r6.sender_avatar_url) == false) goto L31;
        if (Internal.equals(this.msg, r6.msg) == false) goto L31;
        if (Internal.equals(this.priority, r6.priority) == false) goto L31;
        if (Internal.equals(this.pop_url, r6.pop_url) == false) goto L31;
        if (Internal.equals(this.skin_url, r6.skin_url) == false) goto L31;
        if (Internal.equals(this.font_color, r6.font_color) == false) goto L31;
        if (this.card.equals(r6.card) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sender;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.sender_vip_lv;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.sender_noble_lv;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.sender_avatar_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.msg;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.priority;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.pop_url;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.skin_url;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.font_color;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = ((r26 + r3) * 37) + this.card.hashCode();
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
        r0.sender = this.sender.longValue();
        r0.sender_vip_lv = this.sender_vip_lv.intValue();
        r0.sender_noble_lv = this.sender_noble_lv.intValue();
        r0.sender_avatar_url = this.sender_avatar_url;
        r0.msg = this.msg;
        r0.priority = this.priority.longValue();
        r0.pop_url = this.pop_url;
        r0.skin_url = this.skin_url;
        r0.font_color = this.font_color;
        r0.card = Internal.copyOf(this.card);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
