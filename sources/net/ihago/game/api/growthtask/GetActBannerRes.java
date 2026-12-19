package net.ihago.game.api.growthtask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetActBannerRes extends AndroidMessage<GetActBannerRes, Builder> {
    public static final ProtoAdapter<GetActBannerRes> ADAPTER = null;
    public static final Parcelable.Creator<GetActBannerRes> CREATOR = null;
    public static final String DEFAULT_ACT_URL = "";
    public static final Long DEFAULT_CURRENT_EXPERIENCE = null;
    public static final Integer DEFAULT_GRADE = null;
    public static final String DEFAULT_MEDAL_ICON = "";
    public static final Long DEFAULT_NEXT_GRADE_EXPERIENCE = null;
    public static final Boolean DEFAULT_NO_PERMISSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String act_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long current_experience;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public final Integer grade;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String medal_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long next_grade_experience;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 20)
    public final Boolean no_permission;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetActBannerRes, Builder> {
        public String act_url;
        public long current_experience;
        public int grade;
        public String medal_icon;
        public long next_grade_experience;
        public boolean no_permission;
        public Result result;

        public Builder() {
        }

        public Builder act_url(String r1) {
            this.act_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetActBannerRes build() {
            return new GetActBannerRes(this.result, Integer.valueOf(this.grade), this.medal_icon, Long.valueOf(this.current_experience), Long.valueOf(this.next_grade_experience), this.act_url, Boolean.valueOf(this.no_permission), super.buildUnknownFields());
        }

        public Builder current_experience(Long r3) {
            this.current_experience = r3.longValue();
            return this;
        }

        public Builder grade(Integer r1) {
            this.grade = r1.intValue();
            return this;
        }

        public Builder medal_icon(String r1) {
            this.medal_icon = r1;
            return this;
        }

        public Builder next_grade_experience(Long r3) {
            this.next_grade_experience = r3.longValue();
            return this;
        }

        public Builder no_permission(Boolean r1) {
            this.no_permission = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetActBannerRes> r0 = ProtoAdapter.newMessageAdapter(GetActBannerRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_GRADE = 0;
        DEFAULT_CURRENT_EXPERIENCE = 0L;
        DEFAULT_NEXT_GRADE_EXPERIENCE = 0L;
        DEFAULT_NO_PERMISSION = Boolean.FALSE;
    }

    public GetActBannerRes(Result r10, Integer r11, String r12, Long r13, Long r14, String r15, Boolean r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public GetActBannerRes(Result r2, Integer r3, String r4, Long r5, Long r6, String r7, Boolean r8, ByteString r9) {
        super(ADAPTER, r9);
        this.result = r2;
        this.grade = r3;
        this.medal_icon = r4;
        this.current_experience = r5;
        this.next_grade_experience = r6;
        this.act_url = r7;
        this.no_permission = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetActBannerRes) == true) goto L8;
        return false;
    L8:
        GetActBannerRes r6 = (GetActBannerRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L25;
        if (Internal.equals(this.grade, r6.grade) == false) goto L25;
        if (Internal.equals(this.medal_icon, r6.medal_icon) == false) goto L25;
        if (Internal.equals(this.current_experience, r6.current_experience) == false) goto L25;
        if (Internal.equals(this.next_grade_experience, r6.next_grade_experience) == false) goto L25;
        if (Internal.equals(this.act_url, r6.act_url) == false) goto L25;
        if (Internal.equals(this.no_permission, r6.no_permission) == false) goto L25;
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
        Integer r6 = this.grade;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.medal_icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.current_experience;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.next_grade_experience;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.act_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.no_permission;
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
        r0.grade = this.grade.intValue();
        r0.medal_icon = this.medal_icon;
        r0.current_experience = this.current_experience.longValue();
        r0.next_grade_experience = this.next_grade_experience.longValue();
        r0.act_url = this.act_url;
        r0.no_permission = this.no_permission.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
