package net.ihago.money.api.floatingwindow;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CountDownItem extends AndroidMessage<CountDownItem, Builder> {
    public static final ProtoAdapter<CountDownItem> ADAPTER = null;
    public static final Parcelable.Creator<CountDownItem> CREATOR = null;
    public static final String DEFAULT_COLOR = "";
    public static final Integer DEFAULT_CUR = null;
    public static final Integer DEFAULT_STEP_CNT = null;
    public static final Integer DEFAULT_STEP_SECONDS = null;
    public static final Integer DEFAULT_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer cur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer step_cnt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer step_seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer total;

    public static final class Builder extends Message.Builder<CountDownItem, Builder> {
        public String color;
        public int cur;
        public int step_cnt;
        public int step_seconds;
        public int total;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CountDownItem build() {
            return new CountDownItem(Integer.valueOf(this.cur), Integer.valueOf(this.total), Integer.valueOf(this.step_seconds), Integer.valueOf(this.step_cnt), this.color, super.buildUnknownFields());
        }

        public Builder color(String r1) {
            this.color = r1;
            return this;
        }

        public Builder cur(Integer r1) {
            this.cur = r1.intValue();
            return this;
        }

        public Builder step_cnt(Integer r1) {
            this.step_cnt = r1.intValue();
            return this;
        }

        public Builder step_seconds(Integer r1) {
            this.step_seconds = r1.intValue();
            return this;
        }

        public Builder total(Integer r1) {
            this.total = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<CountDownItem> r0 = ProtoAdapter.newMessageAdapter(CountDownItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CUR = 0;
        DEFAULT_TOTAL = 0;
        DEFAULT_STEP_SECONDS = 0;
        DEFAULT_STEP_CNT = 0;
    }

    public CountDownItem(Integer r8, Integer r9, Integer r10, Integer r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CountDownItem(Integer r2, Integer r3, Integer r4, Integer r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.cur = r2;
        this.total = r3;
        this.step_seconds = r4;
        this.step_cnt = r5;
        this.color = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CountDownItem) == true) goto L8;
        return false;
    L8:
        CountDownItem r6 = (CountDownItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.cur, r6.cur) == false) goto L21;
        if (Internal.equals(this.total, r6.total) == false) goto L21;
        if (Internal.equals(this.step_seconds, r6.step_seconds) == false) goto L21;
        if (Internal.equals(this.step_cnt, r6.step_cnt) == false) goto L21;
        if (Internal.equals(this.color, r6.color) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.cur;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.total;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.step_seconds;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.step_cnt;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.color;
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
        r0.cur = this.cur.intValue();
        r0.total = this.total.intValue();
        r0.step_seconds = this.step_seconds.intValue();
        r0.step_cnt = this.step_cnt.intValue();
        r0.color = this.color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
