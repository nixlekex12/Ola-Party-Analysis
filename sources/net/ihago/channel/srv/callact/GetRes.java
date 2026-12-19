package net.ihago.channel.srv.callact;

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
public final class GetRes extends AndroidMessage<GetRes, Builder> {
    public static final ProtoAdapter<GetRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRes> CREATOR = null;
    public static final Integer DEFAULT_CHANNEL_ROLE = null;
    public static final Boolean DEFAULT_IS_UID_BOOKED = null;
    public static final String DEFAULT_OFFICIAL_LABEL = "";
    public static final String DEFAULT_THEME_NAME = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActInfo#ADAPTER", tag = 10)
    public final ActInfo act_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer channel_role;

    @WireField(adapter = "biz.CInfo#ADAPTER", tag = 13)
    public final CInfo cinfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean is_uid_booked;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public final String official_label;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String theme_name;

    public static final class Builder extends Message.Builder<GetRes, Builder> {
        public ActInfo act_info;
        public int channel_role;
        public CInfo cinfo;
        public boolean is_uid_booked;
        public String official_label;
        public Result result;
        public String theme_name;

        public Builder() {
        }

        public Builder act_info(ActInfo r1) {
            this.act_info = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRes build() {
            return new GetRes(this.result, this.act_info, Boolean.valueOf(this.is_uid_booked), Integer.valueOf(this.channel_role), this.cinfo, this.theme_name, this.official_label, super.buildUnknownFields());
        }

        public Builder channel_role(Integer r1) {
            this.channel_role = r1.intValue();
            return this;
        }

        public Builder cinfo(CInfo r1) {
            this.cinfo = r1;
            return this;
        }

        public Builder is_uid_booked(Boolean r1) {
            this.is_uid_booked = r1.booleanValue();
            return this;
        }

        public Builder official_label(String r1) {
            this.official_label = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder theme_name(String r1) {
            this.theme_name = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRes> r0 = ProtoAdapter.newMessageAdapter(GetRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_IS_UID_BOOKED = Boolean.FALSE;
        DEFAULT_CHANNEL_ROLE = 0;
    }

    public GetRes(Result r10, ActInfo r11, Boolean r12, Integer r13, CInfo r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetRes(Result r2, ActInfo r3, Boolean r4, Integer r5, CInfo r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.act_info = r3;
        this.is_uid_booked = r4;
        this.channel_role = r5;
        this.cinfo = r6;
        this.theme_name = r7;
        this.official_label = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRes) == true) goto L8;
        return false;
    L8:
        GetRes r6 = (GetRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.act_info, r6.act_info) == false) goto L25;
        if (Internal.equals(this.is_uid_booked, r6.is_uid_booked) == false) goto L25;
        if (Internal.equals(this.channel_role, r6.channel_role) == false) goto L25;
        if (Internal.equals(this.cinfo, r6.cinfo) == false) goto L25;
        if (Internal.equals(this.theme_name, r6.theme_name) == false) goto L25;
        if (Internal.equals(this.official_label, r6.official_label) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ActInfo r6 = this.act_info;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.is_uid_booked;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.channel_role;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CInfo r15 = this.cinfo;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.theme_name;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.official_label;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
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
        r0.act_info = this.act_info;
        r0.is_uid_booked = this.is_uid_booked.booleanValue();
        r0.channel_role = this.channel_role.intValue();
        r0.cinfo = this.cinfo;
        r0.theme_name = this.theme_name;
        r0.official_label = this.official_label;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
