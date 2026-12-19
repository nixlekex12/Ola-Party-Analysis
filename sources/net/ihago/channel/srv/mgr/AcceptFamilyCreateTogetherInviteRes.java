package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import biz.CInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AcceptFamilyCreateTogetherInviteRes extends AndroidMessage<AcceptFamilyCreateTogetherInviteRes, Builder> {
    public static final ProtoAdapter<AcceptFamilyCreateTogetherInviteRes> ADAPTER = null;
    public static final Parcelable.Creator<AcceptFamilyCreateTogetherInviteRes> CREATOR = null;
    public static final Long DEFAULT_FAMILY_FROZE_SETTING = null;
    public static final Long DEFAULT_LEAVE_FAMILY_FROZE_MIN = null;
    public static final String DEFAULT_OTHER_FAMILY_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 10)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long family_froze_setting;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long leave_family_froze_min;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String other_family_name;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<AcceptFamilyCreateTogetherInviteRes, Builder> {
        public CInfo cinfo;
        public long family_froze_setting;
        public long leave_family_froze_min;
        public String other_family_name;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AcceptFamilyCreateTogetherInviteRes build() {
            return new AcceptFamilyCreateTogetherInviteRes(this.result, this.cinfo, Long.valueOf(this.leave_family_froze_min), this.other_family_name, Long.valueOf(this.family_froze_setting), super.buildUnknownFields());
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder family_froze_setting(Long r3) {
            this.family_froze_setting = r3.longValue();
            return this;
        }

        public Builder leave_family_froze_min(Long r3) {
            this.leave_family_froze_min = r3.longValue();
            return this;
        }

        public Builder other_family_name(String r1) {
            this.other_family_name = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AcceptFamilyCreateTogetherInviteRes> r0 = ProtoAdapter.newMessageAdapter(AcceptFamilyCreateTogetherInviteRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEAVE_FAMILY_FROZE_MIN = 0L;
        DEFAULT_FAMILY_FROZE_SETTING = 0L;
    }

    public AcceptFamilyCreateTogetherInviteRes(Result r8, CInfo r9, Long r10, String r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public AcceptFamilyCreateTogetherInviteRes(Result r2, CInfo r3, Long r4, String r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.cinfo = r3;
        this.leave_family_froze_min = r4;
        this.other_family_name = r5;
        this.family_froze_setting = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcceptFamilyCreateTogetherInviteRes) == true) goto L8;
        return false;
    L8:
        AcceptFamilyCreateTogetherInviteRes r6 = (AcceptFamilyCreateTogetherInviteRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L21;
        if (Internal.equals(this.leave_family_froze_min, r6.leave_family_froze_min) == false) goto L21;
        if (Internal.equals(this.other_family_name, r6.other_family_name) == false) goto L21;
        if (Internal.equals(this.family_froze_setting, r6.family_froze_setting) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        CInfo r6 = this.cinfo;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.leave_family_froze_min;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.other_family_name;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.family_froze_setting;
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
        r0.result = this.result;
        r0.cinfo = this.cinfo;
        r0.leave_family_froze_min = this.leave_family_froze_min.longValue();
        r0.other_family_name = this.other_family_name;
        r0.family_froze_setting = this.family_froze_setting.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
