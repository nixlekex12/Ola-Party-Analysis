package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import biz.CInfo;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ActDetail extends AndroidMessage<ActDetail, Builder> {
    public static final ProtoAdapter<ActDetail> ADAPTER = null;
    public static final Parcelable.Creator<ActDetail> CREATOR = null;
    public static final Long DEFAULT_BOOK_TOTAL = null;
    public static final Boolean DEFAULT_IS_UID_BOOKED = null;
    public static final Long DEFAULT_ONLINES = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActInfo#ADAPTER", tag = 1)
    public final ActInfo act_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long book_total;

    @WireField(adapter = "biz.UserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UserInfo> book_users;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 5)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean is_uid_booked;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long onlines;

    public static final class Builder extends Message.Builder<ActDetail, Builder> {
        public ActInfo act_info;
        public long book_total;
        public List<UserInfo> book_users;
        public CInfo cinfo;
        public boolean is_uid_booked;
        public long onlines;

        public Builder() {
            this.book_users = Internal.newMutableList();
        }

        public Builder act_info(ActInfo r1) {
            this.act_info = r1;
            return this;
        }

        public Builder book_total(Long r3) {
            this.book_total = r3.longValue();
            return this;
        }

        public Builder book_users(List<UserInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.book_users = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ActDetail build() {
            return new ActDetail(this.act_info, Long.valueOf(this.book_total), this.book_users, Boolean.valueOf(this.is_uid_booked), this.cinfo, Long.valueOf(this.onlines), super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder is_uid_booked(Boolean r1) {
            this.is_uid_booked = r1.booleanValue();
            return this;
        }

        public Builder onlines(Long r3) {
            this.onlines = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ActDetail> r0 = ProtoAdapter.newMessageAdapter(ActDetail.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BOOK_TOTAL = 0L;
        DEFAULT_IS_UID_BOOKED = Boolean.FALSE;
        DEFAULT_ONLINES = 0L;
    }

    public ActDetail(ActInfo r9, Long r10, List<UserInfo> r11, Boolean r12, CInfo r13, Long r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ActDetail(ActInfo r2, Long r3, List<UserInfo> r4, Boolean r5, CInfo r6, Long r7, ByteString r8) {
        super(ADAPTER, r8);
        this.act_info = r2;
        this.book_total = r3;
        this.book_users = Internal.immutableCopyOf("book_users", r4);
        this.is_uid_booked = r5;
        this.cinfo = r6;
        this.onlines = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ActDetail) == true) goto L8;
        return false;
    L8:
        ActDetail r6 = (ActDetail) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.act_info, r6.act_info) == false) goto L23;
        if (Internal.equals(this.book_total, r6.book_total) == false) goto L23;
        if (this.book_users.equals(r6.book_users) == false) goto L23;
        if (Internal.equals(this.is_uid_booked, r6.is_uid_booked) == false) goto L23;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L23;
        if (Internal.equals(this.onlines, r6.onlines) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        ActInfo r2 = this.act_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.book_total;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.book_users.hashCode()) * 37;
        Boolean r9 = this.is_uid_booked;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CInfo r12 = this.cinfo;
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
        r0.act_info = this.act_info;
        r0.book_total = this.book_total.longValue();
        r0.book_users = Internal.copyOf(this.book_users);
        r0.is_uid_booked = this.is_uid_booked.booleanValue();
        r0.cinfo = this.cinfo;
        r0.onlines = this.onlines.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
