package net.ihago.money.api.diyshirt;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class MyWorks extends AndroidMessage<MyWorks, Builder> {
    public static final ProtoAdapter<MyWorks> ADAPTER = null;
    public static final Parcelable.Creator<MyWorks> CREATOR = null;
    public static final String DEFAULT_NO = "";
    public static final Boolean DEFAULT_PUBLIC_ = null;
    public static final Long DEFAULT_SALES = null;
    public static final Integer DEFAULT_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String no;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean public_;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 2)
    public final Reward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long sales;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer status;

    public static final class Builder extends Message.Builder<MyWorks, Builder> {
        public String no;
        public boolean public_;
        public Reward reward;
        public long sales;
        public int status;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public MyWorks build() {
            return new MyWorks(this.no, this.reward, Boolean.valueOf(this.public_), Integer.valueOf(this.status), Long.valueOf(this.sales), super.buildUnknownFields());
        }

        public Builder no(String r1) {
            this.no = r1;
            return this;
        }

        public Builder public_(Boolean r1) {
            this.public_ = r1.booleanValue();
            return this;
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder sales(Long r3) {
            this.sales = r3.longValue();
            return this;
        }

        public Builder status(Integer r1) {
            this.status = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<MyWorks> r0 = ProtoAdapter.newMessageAdapter(MyWorks.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PUBLIC_ = Boolean.FALSE;
        DEFAULT_STATUS = 0;
        DEFAULT_SALES = 0L;
    }

    public MyWorks(String r8, Reward r9, Boolean r10, Integer r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public MyWorks(String r2, Reward r3, Boolean r4, Integer r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.no = r2;
        this.reward = r3;
        this.public_ = r4;
        this.status = r5;
        this.sales = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof MyWorks) == true) goto L8;
        return false;
    L8:
        MyWorks r6 = (MyWorks) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.no, r6.no) == false) goto L21;
        if (Internal.equals(this.reward, r6.reward) == false) goto L21;
        if (Internal.equals(this.public_, r6.public_) == false) goto L21;
        if (Internal.equals(this.status, r6.status) == false) goto L21;
        if (Internal.equals(this.sales, r6.sales) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.no;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Reward r6 = this.reward;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.public_;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.sales;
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
        r0.no = this.no;
        r0.reward = this.reward;
        r0.public_ = this.public_.booleanValue();
        r0.status = this.status.intValue();
        r0.sales = this.sales.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
