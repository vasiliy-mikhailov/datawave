package datawave.marking;

import java.nio.charset.StandardCharsets;

import org.apache.accumulo.access.Access;
import org.apache.accumulo.access.AccessExpression;
import org.apache.accumulo.core.security.ColumnVisibility;
import org.apache.hadoop.io.Text;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonAutoDetect(getterVisibility = JsonAutoDetect.Visibility.NONE, isGetterVisibility = JsonAutoDetect.Visibility.NONE)
public class AccessExpressionMarkings implements Markings<AccessExpression> {
    public static final Access ACCESS = Access.builder().build();

    public static final String COLUMN_VISIBILITY_KEY = "columnVisibility";

    private final AccessExpression accessExpression;

    @Override
    public AccessExpression getMarkings() {
        return getAccessExpression();
    }

    @Override
    public AccessExpression toAccessExpression() {
        return accessExpression;
    }

    @Override
    public ColumnVisibility toColumnVisibility() {
        return AccessExpressionUtil.toColumnVisibility(AccessExpressionUtil.normalize(accessExpression));
    }

    @Override
    public boolean isEmpty() {
        return accessExpression == null || accessExpression.getExpression().isEmpty();
    }

    @JsonProperty(COLUMN_VISIBILITY_KEY)
    public String getColumnVisibilityString() {
        return accessExpression != null ? accessExpression.getExpression() : "";
    }

    @JsonCreator
    public static AccessExpressionMarkings create(@JsonProperty(COLUMN_VISIBILITY_KEY) String ae) {
        return AccessExpressionMarkings.builder().accessExpression(ACCESS.newExpression(ae != null ? ae : "")).build();
    }

    public static AccessExpressionMarkings createMarkings(ColumnVisibility cv) {
        if (null == cv) {
            return null;
        }
        return create(new String(cv.getExpression(), StandardCharsets.UTF_8));
    }

    public static AccessExpressionMarkings createMarkings(AccessExpression ae) {
        if (null == ae) {
            return null;
        }
        return create(ae.getExpression());
    }

    public static AccessExpressionMarkings createMarkings(Text cv) {
        if (null == cv) {
            return null;
        }
        return create(cv.toString());
    }

    public static AccessExpressionMarkings createMarkings(String cv) {
        if (null == cv) {
            return null;
        }
        return create(cv);
    }
}
