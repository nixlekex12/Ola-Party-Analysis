package androidx.core.widget;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata
public final class TextViewKt$addTextChangedListener$1 extends Lambda implements kotlin.jvm.functions.o<CharSequence, Integer, Integer, Integer, Unit> {
    public static final TextViewKt$addTextChangedListener$1 INSTANCE = null;

    static {
        INSTANCE = new TextViewKt$addTextChangedListener$1();
    }

    public TextViewKt$addTextChangedListener$1() {
        super(4);
    }

    @Override // kotlin.jvm.functions.o
    public /* bridge */ /* synthetic */ Unit invoke(CharSequence r1, Integer r2, Integer r3, Integer r4) {
        invoke(r1, r2.intValue(), r3.intValue(), r4.intValue());
        return Unit.a;
    }

    public final void invoke(@Nullable CharSequence r1, int r2, int r3, int r4) {
    }
}
