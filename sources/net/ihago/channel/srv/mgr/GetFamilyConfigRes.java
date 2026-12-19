package net.ihago.channel.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyConfigRes extends AndroidMessage<GetFamilyConfigRes, Builder> {
    public static final ProtoAdapter<GetFamilyConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyConfigRes> CREATOR = null;
    public static final Long DEFAULT_DISBAND_FAMILY_FROZE_HOURS = null;
    public static final Integer DEFAULT_LEAVE_FAMILY_FROZE = null;
    public static final Boolean DEFAULT_SHOW_ENTRY = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long disband_family_froze_hours;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer leave_family_froze;

    @WireField(adapter = "net.ihago.channel.srv.mgr.CreateFamilyPermitConfig#ADAPTER", tag = 12)
    public final CreateFamilyPermitConfig permit_config;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean show_entry;

    public static final class Builder extends Message.Builder<GetFamilyConfigRes, Builder> {
        public long disband_family_froze_hours;
        public int leave_family_froze;
        public CreateFamilyPermitConfig permit_config;
        public Result result;
        public boolean show_entry;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyConfigRes build() {
            return new GetFamilyConfigRes(this.result, Boolean.valueOf(this.show_entry), Integer.valueOf(this.leave_family_froze), this.permit_config, Long.valueOf(this.disband_family_froze_hours), super.buildUnknownFields());
        }

        public Builder disband_family_froze_hours(Long r3) {
            this.disband_family_froze_hours = r3.longValue();
            return this;
        }

        public Builder leave_family_froze(Integer r1) {
            this.leave_family_froze = r1.intValue();
            return this;
        }

        public Builder permit_config(CreateFamilyPermitConfig r1) {
            this.permit_config = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_entry(Boolean r1) {
            this.show_entry = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetFamilyConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW_ENTRY = Boolean.FALSE;
        DEFAULT_LEAVE_FAMILY_FROZE = 0;
        DEFAULT_DISBAND_FAMILY_FROZE_HOURS = 0L;
    }

    public GetFamilyConfigRes(Result r8, Boolean r9, Integer r10, CreateFamilyPermitConfig r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetFamilyConfigRes(Result r2, Boolean r3, Integer r4, CreateFamilyPermitConfig r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.show_entry = r3;
        this.leave_family_froze = r4;
        this.permit_config = r5;
        this.disband_family_froze_hours = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyConfigRes) == true) goto L8;
        return false;
    L8:
        GetFamilyConfigRes r6 = (GetFamilyConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.show_entry, r6.show_entry) == false) goto L21;
        if (Internal.equals(this.leave_family_froze, r6.leave_family_froze) == false) goto L21;
        if (Internal.equals(this.permit_config, r6.permit_config) == false) goto L21;
        if (Internal.equals(this.disband_family_froze_hours, r6.disband_family_froze_hours) == false) goto L21;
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
        Boolean r6 = this.show_entry;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.leave_family_froze;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CreateFamilyPermitConfig r12 = this.permit_config;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.disband_family_froze_hours;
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
        r0.show_entry = this.show_entry.booleanValue();
        r0.leave_family_froze = this.leave_family_froze.intValue();
        r0.permit_config = this.permit_config;
        r0.disband_family_froze_hours = this.disband_family_froze_hours.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
