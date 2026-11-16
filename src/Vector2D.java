public class Vector2D {

    float x;
    float y;

    public Vector2D (float x, float y) {
        this.x = x;
        this.y = y;
    }

    public Vector2D add (Vector2D a) {
        return new Vector2D(this.x + a.x, this.y + a.y);
    }

    public Vector2D scalar (Vector2D a) {
        return new Vector2D(this.x * a.x, this.y * a.y);
    }

    public Vector2D scalar (float a) {
        return new Vector2D(a * this.x, a * this.y);
    }

    public float magnitude () {
        return (float) Math.sqrt(Math.pow(this.x, 2) + Math.pow(this.y, 2));
    }

    public Vector2D normalised () {
        return this.scalar(1/this.magnitude());
    }
}

void main() {

}