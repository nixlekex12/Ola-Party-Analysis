package ikxd.informAgainst;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class FeedbackNotify extends AndroidMessage<FeedbackNotify, Builder> {
    public static final ProtoAdapter<FeedbackNotify> ADAPTER = null;
    public static final Parcelable.Creator<FeedbackNotify> CREATOR = null;
    public static final Long DEFAULT_BEGIN = null;
    public static final Long DEFAULT_END = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    public static final class Builder extends Message.Builder<FeedbackNotify, Builder> {
        public long begin;
        public long end;
        public String title;

        public Builder() {
        }

        public Builder begin(Long r3) {
            this.begin = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FeedbackNotify build() {
            return new FeedbackNotify(this.title, Long.valueOf(this.begin), Long.valueOf(this.end), super.buildUnknownFields());
        }

        public Builder end(Long r3) {
            this.end = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<FeedbackNotify> r0 = ProtoAdapter.newMessageAdapter(FeedbackNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_BEGIN = 0L;
        DEFAULT_END = 0L;
    }

    public FeedbackNotify(String r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public FeedbackNotify(String r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.title = r2;
        this.begin = r3;
        this.end = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FeedbackNotify) == true) goto L8;
        return false;
    L8:
        FeedbackNotify r6 = (FeedbackNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.title, r6.title) == false) goto L17;
        if (Internal.equals(this.begin, r6.begin) == false) goto L17;
        if (Internal.equals(this.end, r6.end) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.begin;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.end;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.title = this.title;
        r0.begin = this.begin.longValue();
        r0.end = this.end.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
