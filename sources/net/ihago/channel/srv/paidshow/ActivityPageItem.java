package net.ihago.channel.srv.paidshow;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ActivityPageItem extends AndroidMessage<ActivityPageItem, Builder> {
    public static final ProtoAdapter<ActivityPageItem> ADAPTER = null;
    public static final Parcelable.Creator<ActivityPageItem> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_COVER = "";
    public static final Long DEFAULT_ONLINES = null;
    public static final Long DEFAULT_TICKET = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 3)
    public final UserInfo anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String cover;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long onlines;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long ticket;

    public static final class Builder extends Message.Builder<ActivityPageItem, Builder> {
        public UserInfo anchor;
        public String cid;
        public String cover;
        public long onlines;
        public long ticket;

        public Builder() {
        }

        public Builder anchor(UserInfo r1) {
            this.anchor = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActivityPageItem build() {
            return new ActivityPageItem(this.cid, this.cover, this.anchor, Long.valueOf(this.ticket), Long.valueOf(this.onlines), super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder cover(String r1) {
            this.cover = r1;
            return this;
        }

        public Builder onlines(Long r3) {
            this.onlines = r3.longValue();
            return this;
        }

        public Builder ticket(Long r3) {
            this.ticket = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActivityPageItem> r0 = ProtoAdapter.newMessageAdapter(ActivityPageItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TICKET = 0L;
        DEFAULT_ONLINES = 0L;
    }

    public ActivityPageItem(String r8, String r9, UserInfo r10, Long r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ActivityPageItem(String r2, String r3, UserInfo r4, Long r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cid = r2;
        this.cover = r3;
        this.anchor = r4;
        this.ticket = r5;
        this.onlines = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActivityPageItem) == true) goto L8;
        return false;
    L8:
        ActivityPageItem r6 = (ActivityPageItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L21;
        if (Internal.equals(this.cover, r6.cover) == false) goto L21;
        if (Internal.equals(this.anchor, r6.anchor) == false) goto L21;
        if (Internal.equals(this.ticket, r6.ticket) == false) goto L21;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.cover;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserInfo r9 = this.anchor;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.ticket;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.onlines;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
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
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.cid = this.cid;
        r0.cover = this.cover;
        r0.anchor = this.anchor;
        r0.ticket = this.ticket.longValue();
        r0.onlines = this.onlines.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
