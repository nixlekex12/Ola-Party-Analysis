package kotlin;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.annotation.MustBeDocumented;

/* JADX WARN: Classes with same name are omitted, all sources:
  assets/audience_network.dex
  classes10.dex
 */
/* JADX WARN: Method from annotation default annotation not found: errorSince */
/* JADX WARN: Method from annotation default annotation not found: hiddenSince */
/* JADX WARN: Method from annotation default annotation not found: warningSince */
/* JADX INFO: loaded from: classes10.dex */
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.ANNOTATION_TYPE})
@SinceKotlin
@MustBeDocumented
@kotlin.annotation.Target
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface DeprecatedSinceKotlin {
}
