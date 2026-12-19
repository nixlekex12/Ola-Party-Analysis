package ikxd.appweb;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class NewGameKVNotify extends AndroidMessage<NewGameKVNotify, Builder> {
    public static final ProtoAdapter<NewGameKVNotify> ADAPTER = null;
    public static final Parcelable.Creator<NewGameKVNotify> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "ikxd.appweb.GameKV#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<GameKV> kv;

    public static final class Builder extends Message.Builder<NewGameKVNotify, Builder> {
        public List<GameKV> kv;

        public Builder() {
            this.kv = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NewGameKVNotify build() {
            return new NewGameKVNotify(this.kv, super.buildUnknownFields());
        }

        public Builder kv(List<GameKV> r1) {
            Internal.checkElementsNotNull(r1);
            this.kv = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NewGameKVNotify> r0 = ProtoAdapter.newMessageAdapter(NewGameKVNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NewGameKVNotify(List<GameKV> r2) {
        this(r2, ByteString.EMPTY);
    }

    public NewGameKVNotify(List<GameKV> r2, ByteString r3) {
        super(ADAPTER, r3);
        this.kv = Internal.immutableCopyOf("kv", r2);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NewGameKVNotify) == true) goto L8;
        return false;
    L8:
        NewGameKVNotify r6 = (NewGameKVNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L13:
        return false;
    L11:
        if (this.kv.equals(r6.kv) == false) goto L13;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L6;
        int r1 = (unknownFields().hashCode() * 37) + this.kv.hashCode();
        this.hashCode = r1;
        return r1;
    L6:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.kv = Internal.copyOf(this.kv);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
