package net.ihago.room.api.calculator;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListSpinGameRes extends AndroidMessage<ListSpinGameRes, Builder> {
    public static final ProtoAdapter<ListSpinGameRes> ADAPTER = null;
    public static final Parcelable.Creator<ListSpinGameRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS_SPIN_RIGHT = null;
    public static final Long DEFAULT_SEARCH_MAX_DAYS = null;
    public static final String DEFAULT_WEB_URL = "";
    public static final Long DEFAULT_WIN_ONE_SCORE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean has_spin_right;

    @WireField(adapter = "net.ihago.room.api.calculator.SpinGame#ADAPTER", label = WireField.Label.REPEATED, tag = 20)
    public final List<SpinGame> record;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long search_max_days;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String web_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long win_one_score;

    public static final class Builder extends Message.Builder<ListSpinGameRes, Builder> {
        public boolean has_spin_right;
        public List<SpinGame> record;
        public Result result;
        public long search_max_days;
        public String web_url;
        public long win_one_score;

        public Builder() {
            this.record = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListSpinGameRes build() {
            return new ListSpinGameRes(this.result, Boolean.valueOf(this.has_spin_right), Long.valueOf(this.search_max_days), Long.valueOf(this.win_one_score), this.web_url, this.record, super.buildUnknownFields());
        }

        public Builder has_spin_right(Boolean r1) {
            this.has_spin_right = r1.booleanValue();
            return this;
        }

        public Builder record(List<SpinGame> r1) {
            Internal.checkElementsNotNull(r1);
            this.record = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder search_max_days(Long r3) {
            this.search_max_days = r3.longValue();
            return this;
        }

        public Builder web_url(String r1) {
            this.web_url = r1;
            return this;
        }

        public Builder win_one_score(Long r3) {
            this.win_one_score = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ListSpinGameRes> r0 = ProtoAdapter.newMessageAdapter(ListSpinGameRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_HAS_SPIN_RIGHT = Boolean.FALSE;
        DEFAULT_SEARCH_MAX_DAYS = 0L;
        DEFAULT_WIN_ONE_SCORE = 0L;
    }

    public ListSpinGameRes(Result r9, Boolean r10, Long r11, Long r12, String r13, List<SpinGame> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public ListSpinGameRes(Result r2, Boolean r3, Long r4, Long r5, String r6, List<SpinGame> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.has_spin_right = r3;
        this.search_max_days = r4;
        this.win_one_score = r5;
        this.web_url = r6;
        this.record = Internal.immutableCopyOf("record", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListSpinGameRes) == true) goto L8;
        return false;
    L8:
        ListSpinGameRes r6 = (ListSpinGameRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.has_spin_right, r6.has_spin_right) == false) goto L23;
        if (Internal.equals(this.search_max_days, r6.search_max_days) == false) goto L23;
        if (Internal.equals(this.win_one_score, r6.win_one_score) == false) goto L23;
        if (Internal.equals(this.web_url, r6.web_url) == false) goto L23;
        if (this.record.equals(r6.record) == false) goto L23;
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
        Boolean r6 = this.has_spin_right;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.search_max_days;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.win_one_score;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.web_url;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = ((r14 + r3) * 37) + this.record.hashCode();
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
        r0.has_spin_right = this.has_spin_right.booleanValue();
        r0.search_max_days = this.search_max_days.longValue();
        r0.win_one_score = this.win_one_score.longValue();
        r0.web_url = this.web_url;
        r0.record = Internal.copyOf(this.record);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
