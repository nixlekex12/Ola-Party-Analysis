package common;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class Result extends AndroidMessage<Result, Builder> {
    public static final ProtoAdapter<Result> ADAPTER = null;
    public static final Parcelable.Creator<Result> CREATOR = null;
    public static final Long DEFAULT_ERRCODE = null;
    public static final String DEFAULT_ERRMSG = "";
    public static final Long DEFAULT_MAGIC = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Detail#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<Detail> details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long errcode;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String errmsg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long magic;

    public static final class Builder extends Message.Builder<Result, Builder> {
        public List<Detail> details;
        public long errcode;
        public String errmsg;
        public long magic;

        public Builder() {
            this.details = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Result build() {
            return new Result(Long.valueOf(this.errcode), this.errmsg, Long.valueOf(this.magic), this.details, super.buildUnknownFields());
        }

        public Builder details(List<Detail> r1) {
            Internal.checkElementsNotNull(r1);
            this.details = r1;
            return this;
        }

        public Builder errcode(Long r3) {
            this.errcode = r3.longValue();
            return this;
        }

        public Builder errmsg(String r1) {
            this.errmsg = r1;
            return this;
        }

        public Builder magic(Long r3) {
            this.magic = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<Result> r0 = ProtoAdapter.newMessageAdapter(Result.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ERRCODE = 0L;
        DEFAULT_MAGIC = 0L;
    }

    public Result(Long r7, String r8, Long r9, List<Detail> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public Result(Long r2, String r3, Long r4, List<Detail> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.errcode = r2;
        this.errmsg = r3;
        this.magic = r4;
        this.details = Internal.immutableCopyOf("details", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Result) == true) goto L8;
        return false;
    L8:
        Result r6 = (Result) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.errcode, r6.errcode) == false) goto L19;
        if (Internal.equals(this.errmsg, r6.errmsg) == false) goto L19;
        if (Internal.equals(this.magic, r6.magic) == false) goto L19;
        if (this.details.equals(r6.details) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.errcode;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.errmsg;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.magic;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.details.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.errcode = this.errcode.longValue();
        r0.errmsg = this.errmsg;
        r0.magic = this.magic.longValue();
        r0.details = Internal.copyOf(this.details);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
