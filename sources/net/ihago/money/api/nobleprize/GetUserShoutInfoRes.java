package net.ihago.money.api.nobleprize;

import android.os.Parcelable;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserShoutInfoRes extends AndroidMessage<GetUserShoutInfoRes, Builder> {
    public static final ProtoAdapter<GetUserShoutInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserShoutInfoRes> CREATOR = null;
    public static final Integer DEFAULT_DAILY_LIMIT = null;
    public static final String DEFAULT_FONT_COLOR = "";
    public static final Boolean DEFAULT_HAS = null;
    public static final Boolean DEFAULT_IS_WHITE_LIST = null;
    public static final String DEFAULT_POP_URL = "";
    public static final Integer DEFAULT_REMAIN_CNT = null;
    public static final Long DEFAULT_RESET_SECONDS = null;
    public static final String DEFAULT_SKIN_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer daily_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = TJ.FLAG_FORCESSE2)
    public final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean has;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 30)
    public final Boolean is_white_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 20)
    public final String pop_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public final Integer remain_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public final Long reset_seconds;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE)
    public final String skin_url;

    public static final class Builder extends Message.Builder<GetUserShoutInfoRes, Builder> {
        public int daily_limit;
        public String font_color;
        public boolean has;
        public boolean is_white_list;
        public String pop_url;
        public int remain_cnt;
        public long reset_seconds;
        public Result result;
        public String skin_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserShoutInfoRes build() {
            return new GetUserShoutInfoRes(this.result, Boolean.valueOf(this.has), Integer.valueOf(this.daily_limit), Integer.valueOf(this.remain_cnt), Long.valueOf(this.reset_seconds), this.pop_url, Boolean.valueOf(this.is_white_list), this.skin_url, this.font_color, super.buildUnknownFields());
        }

        public Builder daily_limit(Integer r1) {
            this.daily_limit = r1.intValue();
            return this;
        }

        public Builder font_color(String r1) {
            this.font_color = r1;
            return this;
        }

        public Builder has(Boolean r1) {
            this.has = r1.booleanValue();
            return this;
        }

        public Builder is_white_list(Boolean r1) {
            this.is_white_list = r1.booleanValue();
            return this;
        }

        public Builder pop_url(String r1) {
            this.pop_url = r1;
            return this;
        }

        public Builder remain_cnt(Integer r1) {
            this.remain_cnt = r1.intValue();
            return this;
        }

        public Builder reset_seconds(Long r3) {
            this.reset_seconds = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder skin_url(String r1) {
            this.skin_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserShoutInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetUserShoutInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HAS = r1;
        DEFAULT_DAILY_LIMIT = 0;
        DEFAULT_REMAIN_CNT = 0;
        DEFAULT_RESET_SECONDS = 0L;
        DEFAULT_IS_WHITE_LIST = r1;
    }

    public GetUserShoutInfoRes(Result r12, Boolean r13, Integer r14, Integer r15, Long r16, String r17, Boolean r18, String r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public GetUserShoutInfoRes(Result r2, Boolean r3, Integer r4, Integer r5, Long r6, String r7, Boolean r8, String r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.result = r2;
        this.has = r3;
        this.daily_limit = r4;
        this.remain_cnt = r5;
        this.reset_seconds = r6;
        this.pop_url = r7;
        this.is_white_list = r8;
        this.skin_url = r9;
        this.font_color = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserShoutInfoRes) == true) goto L8;
        return false;
    L8:
        GetUserShoutInfoRes r6 = (GetUserShoutInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L29;
        if (Internal.equals(this.has, r6.has) == false) goto L29;
        if (Internal.equals(this.daily_limit, r6.daily_limit) == false) goto L29;
        if (Internal.equals(this.remain_cnt, r6.remain_cnt) == false) goto L29;
        if (Internal.equals(this.reset_seconds, r6.reset_seconds) == false) goto L29;
        if (Internal.equals(this.pop_url, r6.pop_url) == false) goto L29;
        if (Internal.equals(this.is_white_list, r6.is_white_list) == false) goto L29;
        if (Internal.equals(this.skin_url, r6.skin_url) == false) goto L29;
        if (Internal.equals(this.font_color, r6.font_color) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.has;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.daily_limit;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.remain_cnt;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.reset_seconds;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.pop_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.is_white_list;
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
        r0.result = this.result;
        r0.has = this.has.booleanValue();
        r0.daily_limit = this.daily_limit.intValue();
        r0.remain_cnt = this.remain_cnt.intValue();
        r0.reset_seconds = this.reset_seconds.longValue();
        r0.pop_url = this.pop_url;
        r0.is_white_list = this.is_white_list.booleanValue();
        r0.skin_url = this.skin_url;
        r0.font_color = this.font_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
