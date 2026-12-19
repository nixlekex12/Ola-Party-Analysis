package com.squareup.wire;

import android.os.Parcel;
import android.os.Parcelable;
import com.squareup.wire.Message;
import com.squareup.wire.Message.Builder;
import java.lang.reflect.Array;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.c;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public abstract class AndroidMessage<M extends Message<M, B>, B extends Message.Builder<M, B>> extends Message<M, B> implements Parcelable {
    public static final Companion Companion = null;

    @Metadata
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final <E> Parcelable.Creator<E> newCreator(@NotNull ProtoAdapter<E> r2) {
            Intrinsics.g(r2, "adapter");
            return new ProtoAdapterCreator(r2);
        }
    }

    @Metadata
    private static final class ProtoAdapterCreator<M> implements Parcelable.Creator<M> {
        private final ProtoAdapter<M> adapter;

        public ProtoAdapterCreator(@NotNull ProtoAdapter<M> r2) {
            Intrinsics.g(r2, "adapter");
            this.adapter = r2;
        }

        @Override // android.os.Parcelable.Creator
        public M createFromParcel(@NotNull Parcel r3) {
            Intrinsics.g(r3, "input");
            ProtoAdapter<M> r0 = this.adapter;
            byte[] r4 = r3.createByteArray();
            Intrinsics.d(r4, "input.createByteArray()");
            return r0.decode(r4);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        public M[] newArray(int r2) {
            c<?> r0 = this.adapter.getType();
            if (r0 == null) goto L5;
            Class r1 = a.b(r0);
        L6:
            Object r3 = Array.newInstance(r1, r2);
            if (r3 == null) goto L11;
            return (M[]) ((Object[]) r3);
        L11:
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<M>");
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        Companion = new Companion(null);
    }

    protected AndroidMessage(@NotNull ProtoAdapter<M> r2, @NotNull ByteString r3) {
        Intrinsics.g(r2, "adapter");
        Intrinsics.g(r3, "unknownFields");
        super(r2, r3);
    }

    @JvmStatic
    @NotNull
    public static final <E> Parcelable.Creator<E> newCreator(@NotNull ProtoAdapter<E> r1) {
        return Companion.newCreator(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.g(r1, "dest");
        r1.writeByteArray(encode());
    }
}
