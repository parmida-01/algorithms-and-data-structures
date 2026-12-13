package gad.maze;

public class Walker {

	boolean[][] maze;
	Result result;
	public Walker(boolean[][] maze, Result result) {
		this.maze = maze;
		this.result = result;
	}

	public boolean walk() {
		boolean start = true;

		// current location
		int x = 1;
		int y = 0;

		result.addLocation(1,0);

		// Hand ist auf 0: rechte Wand
		// 1: untere Wand
		// 2: linke Wand
		// 3: obere Wand
		int direction = 0;


		while((!(x ==  1 && y ==0 ) || start) && !(x == maze.length - 1 && y == maze[0].length - 2)){
			switch(direction){
				case 0:
					// wenn keine Wand abbiegen
					// hand wird auf obere Wand sein
					if(!maze[x-1][y]){
						// turn to right
						direction = 3;
						// go straight
						x--;
						result.addLocation(x,y);
						start = false;
					}else if(!maze[x][y+1]){ //rechts wand, vorne frei
						// go straight
						y++;
						result.addLocation(x,y);
						start = false;
					}else{ // rechts und vorne blocked
						// turn
						direction = 1;
					}
					break;
				case 1:
					if(!maze[x][y+1]){
						direction = 0;
						y++;
						result.addLocation(x,y);
						start = false;
					}else if(!maze[x+1][y]){
						x++;
						result.addLocation(x,y);
						start = false;
					}else{
						direction = 2;
					}
					break;
				case 2:
					if(!maze[x+1][y]){
						x++;
						direction = 1;
						result.addLocation(x,y);
						start = false;
					}else if(!maze[x][y-1]){
						y--;
						result.addLocation(x,y);
						start = false;
					}else{
						direction = 3;
					}
					break;
				default:
					if(!maze[x][y-1]){
						y--;
						direction = 2;
						result.addLocation(x,y);
					}else if(!maze[x-1][y]){
						x--;
						result.addLocation(x,y);
					}else{
						direction = 0;
					}
					start = false;
					break;
			}

		}

		return x == maze.length - 1 && y == maze[0].length - 2 ;
	}

	public static void main(String[] args) {
		boolean[][] maze = Maze.generateStandardMaze(10, 10);
		StudentResult result = new StudentResult();
		Walker walker = new Walker(maze, result);
		System.out.println(walker.walk());
		Maze.draw(maze, result);
	}
}
