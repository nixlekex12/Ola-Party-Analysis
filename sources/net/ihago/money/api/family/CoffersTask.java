package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CoffersTask extends AndroidMessage<CoffersTask, Builder> {
    public static final ProtoAdapter<CoffersTask> ADAPTER = null;
    public static final Parcelable.Creator<CoffersTask> CREATOR = null;
    public static final Long DEFAULT_BALANCE = null;
    public static final Long DEFAULT_CUR = null;
    public static final Long DEFAULT_REQUIRE = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long balance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cur;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long require;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;

    public static final class Builder extends Message.Builder<CoffersTask, Builder> {
        public long balance;
        public long cur;
        public long require;
        public String title;

        public Builder() {
        }

        public Builder balance(Long r3) {
            this.balance = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CoffersTask build() {
            return new CoffersTask(Long.valueOf(this.balance), this.title, Long.valueOf(this.require), Long.valueOf(this.cur), super.buildUnknownFields());
        }

        public Builder cur(Long r3) {
            this.cur = r3.longValue();
            return this;
        }

        public Builder require(Long r3) {
            this.require = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CoffersTask> r0 = ProtoAdapter.newMessageAdapter(CoffersTask.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BALANCE = 0L;
        DEFAULT_REQUIRE = 0L;
        DEFAULT_CUR = 0L;
    }

    public CoffersTask(Long r7, String r8, Long r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public CoffersTask(Long r2, String r3, Long r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.balance = r2;
        this.title = r3;
        this.require = r4;
        this.cur = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CoffersTask) == true) goto L8;
        return false;
    L8:
        CoffersTask r6 = (CoffersTask) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.balance, r6.balance) == false) goto L19;
        if (Internal.equals(this.title, r6.title) == false) goto L19;
        if (Internal.equals(this.require, r6.require) == false) goto L19;
        if (Internal.equals(this.cur, r6.cur) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.balance;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.require;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.cur;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.balance = this.balance.longValue();
        r0.title = this.title;
        r0.require = this.require.longValue();
        r0.cur = this.cur.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
